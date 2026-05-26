# Design Document: FirstClub Membership Management System

## System Architecture (ASCII)

```
┌─────────────────────────────────────────────────────────────┐
│                         Driver.java                          │
│                   (Hardcoded Test Data)                      │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│                  MembershipController                        │
│              (API Layer / Facade Pattern)                    │
└──────┬──────────────────┬──────────────────┬────────────────┘
       │                  │                  │
       ▼                  ▼                  ▼
┌─────────────┐   ┌──────────────┐   ┌─────────────┐
│ Membership  │   │    User      │   │  Benefit    │
│  Service    │   │   Service    │   │  Service    │
└──────┬──────┘   └──────┬───────┘   └──────┬──────┘
       │                 │                   │
       │                 │                   │
       ▼                 ▼                   ▼
┌─────────────────────────────────────────────────────────────┐
│                      Model Layer                             │
│  User | Membership | Benefit | MembershipPlan | Tier        │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                    Design Patterns                           │
├─────────────────────────────────────────────────────────────┤
│  Factory    │  MembershipFactory (creates memberships)       │
│  Strategy   │  TierUpgradeStrategy (pluggable algorithms)    │
│  Observer   │  MembershipObserver (event notifications)      │
│  Builder    │  BenefitBuilder (fluent benefit creation)      │
└─────────────────────────────────────────────────────────────┘
```

## Data Flow

### 1. User Subscription Flow
```
User Request
    ↓
Controller.subscribe(userId, plan, tier)
    ↓
UserService.getUser(userId)
    ↓
MembershipFactory.createMembership(userId, plan, tier)
    ↓
MembershipService.subscribe(user, plan, tier)
    ↓
Notify Observers (NotificationObserver, AnalyticsObserver)
    ↓
Return Membership
```

### 2. Auto Tier Upgrade Flow
```
Order Placed
    ↓
Controller.recordOrder(userId, orderValue)
    ↓
UserService.recordOrder() → AtomicInteger.increment()
    ↓
MembershipService.autoUpgradeTier(user)
    ↓
TierUpgradeStrategy.calculateTier(user)
    ↓
If eligible → changeTier() → Notify Observers
```

### 3. Benefit Retrieval Flow
```
Controller.getUserBenefits(userId)
    ↓
UserService.getUser(userId)
    ↓
BenefitService.getBenefitsForMembership(membership)
    ↓
Filter benefits by tier (CopyOnWriteArrayList)
    ↓
Return List<Benefit>
```

## Core Components

### Services Layer

#### MembershipService
- **Responsibility**: Manages membership lifecycle
- **Key Methods**:
  - `subscribe()`: Create new membership
  - `upgradePlan()`: Change subscription plan
  - `changeTier()`: Modify membership tier
  - `autoUpgradeTier()`: Automatic tier calculation
  - `cancelMembership()`: Terminate subscription
- **Concurrency**: Uses `ConcurrentHashMap` for storage
- **Patterns**: Observer (notifies on changes), Strategy (tier calculation)

#### UserService
- **Responsibility**: User management and order tracking
- **Key Methods**:
  - `createUser()`: Register new user
  - `recordOrder()`: Track order metrics
  - `resetMonthlyMetrics()`: Monthly rollover
- **Concurrency**: `ConcurrentHashMap` for user storage

#### BenefitService
- **Responsibility**: Benefit configuration and retrieval
- **Key Methods**:
  - `addBenefit()`: Add new benefit
  - `getBenefitsForTier()`: Filter by tier
  - `getBenefitsForMembership()`: Get user benefits
- **Concurrency**: `CopyOnWriteArrayList` for thread-safe reads

### Model Layer

#### User
- Stores user profile and metrics
- Uses `AtomicInteger` for `totalOrders` and `monthlyOrderValue`
- Thread-safe counter operations

#### Membership
- Represents active subscription
- Tracks plan, tier, dates, and status
- Immutable ID via UUID

#### Benefit
- Configurable membership perk
- Tied to minimum tier requirement
- Created via Builder pattern

### Strategy Pattern

#### TierUpgradeStrategy Interface
```
calculateTier(User) → MembershipTier
```

**Implementations**:
1. **OrderBasedTierStrategy**
   - Silver: Default
   - Gold: 10+ orders OR $5000+ monthly
   - Platinum: 25+ orders OR $15000+ monthly

2. **CohortBasedTierStrategy**
   - VIP/ENTERPRISE cohort → Platinum
   - PREMIUM cohort → Gold
   - Others → OrderBasedTierStrategy

**Runtime Switching**: `membershipService.setTierStrategy(new Strategy())`

### Observer Pattern

#### MembershipObserver Interface
```
onMembershipCreated(User, Membership)
onMembershipUpgraded(User, Membership)
onMembershipCancelled(User, Membership)
onTierChanged(User, Membership)
```

**Implementations**:
1. **NotificationObserver**: User-facing messages
2. **AnalyticsObserver**: Event tracking

**Registration**: `membershipService.addObserver(observer)`

### Factory Pattern

#### MembershipFactory
- `createMembership(userId, plan, tier)`: Full specification
- `createDefaultMembership(userId, plan)`: Default to Silver tier
- Encapsulates UUID generation and initialization

### Builder Pattern

#### BenefitBuilder
```java
new BenefitBuilder()
    .withName("Free Delivery")
    .withDescription("Free delivery on all orders")
    .withRequiredTier(MembershipTier.SILVER)
    .build()
```
- Fluent API for readability
- Validates required fields
- Immutable result

## Concurrency Design

### Thread-Safety Mechanisms

1. **ConcurrentHashMap** (MembershipService, UserService)
   - Lock striping for high concurrency
   - Atomic `putIfAbsent()` operations
   - No external synchronization needed

2. **AtomicInteger** (User model)
   - Lock-free atomic increments
   - `incrementAndGet()` for order counting
   - `addAndGet()` for value accumulation

3. **CopyOnWriteArrayList** (Observers, Benefits)
   - Optimized for read-heavy workloads
   - Safe iteration during modifications
   - No ConcurrentModificationException

4. **ExecutorService** (Driver demo)
   - Thread pool for concurrent order processing
   - Demonstrates real-world usage
   - Proper shutdown handling

### Concurrent Scenarios Handled
- Multiple users subscribing simultaneously
- Concurrent order processing
- Observer notifications during updates
- Benefit retrieval during modifications

## Extension Points

### Adding New Tier Strategy
```java
public class SpendBasedTierStrategy implements TierUpgradeStrategy {
    @Override
    public MembershipTier calculateTier(User user) {
        // Custom logic
    }
}

// Usage
membershipService.setTierStrategy(new SpendBasedTierStrategy());
```

### Adding New Observer
```java
public class EmailObserver implements MembershipObserver {
    @Override
    public void onMembershipCreated(User user, Membership membership) {
        // Send welcome email
    }
    // ... other methods
}

// Usage
membershipService.addObserver(new EmailObserver());
```

### Adding New Benefit
```java
Benefit newBenefit = new BenefitBuilder()
    .withName("Cashback")
    .withDescription("5% cashback on all purchases")
    .withRequiredTier(MembershipTier.GOLD)
    .build();

benefitService.addBenefit(newBenefit);
```

### Adding New Plan
```java
// Extend MembershipPlan enum
BIANNUAL("Bi-Annual", 499, 180)
```

## SOLID Principles in Action

### Single Responsibility
- Each service handles one domain
- Models represent single concepts
- Clear separation of concerns

### Open/Closed
- New strategies without modifying service
- New observers without changing notification logic
- Extensible via interfaces

### Liskov Substitution
- All strategies interchangeable
- All observers interchangeable
- Polymorphic behavior preserved

### Interface Segregation
- Controller exposes only needed APIs
- Observers implement only relevant events
- No fat interfaces

### Dependency Inversion
- Services depend on abstractions (Strategy, Observer)
- Controller depends on service interfaces
- High-level modules independent of low-level details

## Performance Considerations

1. **ConcurrentHashMap**: O(1) average lookup, thread-safe
2. **AtomicInteger**: Lock-free, faster than synchronized
3. **CopyOnWriteArrayList**: O(n) writes, O(1) reads (acceptable for small observer lists)
4. **Enum lookups**: O(1) constant time
5. **Stream filtering**: O(n) but benefits list is small

## Testing Strategy (Interview Discussion)

1. **Unit Tests**: Test each service in isolation
2. **Concurrency Tests**: Verify thread-safety with ExecutorService
3. **Strategy Tests**: Test each tier calculation algorithm
4. **Observer Tests**: Verify notification delivery
5. **Integration Tests**: End-to-end flows via Controller

## Production Readiness Checklist

✅ Thread-safe concurrent operations  
✅ Immutable configuration (enums)  
✅ Unique identifiers (UUID)  
✅ Event-driven architecture (observers)  
✅ Pluggable algorithms (strategies)  
✅ Separation of concerns (layered architecture)  
✅ Extensible design (open/closed principle)  
✅ No external dependencies  
✅ Proper error handling  
✅ Realistic demo scenarios  

---

**Design Philosophy**: Balance between enterprise patterns and interview time constraints. Production-ready architecture without over-engineering.
