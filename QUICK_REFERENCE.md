# Quick Reference Card

## 🚀 Run Commands
```bash
./compile.sh    # Compile the project
./run.sh        # Run the demo
```

## 📦 Package Structure
```
com.firstclub
├── Driver.java                    # Main entry point
├── controller/                    # API Layer
├── service/                       # Business Logic
├── model/                         # Domain Objects
├── factory/                       # Factory Pattern
├── builder/                       # Builder Pattern
├── strategy/                      # Strategy Pattern
└── observer/                      # Observer Pattern
```

## 🎨 Design Patterns Quick Reference

| Pattern | Class | Purpose |
|---------|-------|---------|
| **Factory** | `MembershipFactory` | Creates membership instances |
| **Strategy** | `TierUpgradeStrategy` | Pluggable tier algorithms |
| **Observer** | `MembershipObserver` | Event notifications |
| **Builder** | `BenefitBuilder` | Fluent benefit creation |

## ✅ SOLID Principles Mapping

| Principle | Implementation |
|-----------|----------------|
| **SRP** | Each service handles one domain (User, Membership, Benefit) |
| **OCP** | Add strategies/observers without modifying existing code |
| **LSP** | All strategy/observer implementations are interchangeable |
| **ISP** | Controller exposes only necessary APIs |
| **DIP** | Services depend on abstractions (interfaces) |

## 🔒 Concurrency Mechanisms

| Mechanism | Location | Purpose |
|-----------|----------|---------|
| `ConcurrentHashMap` | Services | Thread-safe storage |
| `AtomicInteger` | User model | Lock-free counters |
| `CopyOnWriteArrayList` | Observers/Benefits | Thread-safe reads |
| `ExecutorService` | Driver demo | Thread pool |

## 📊 Key Classes

### Models
- **User**: User entity with atomic counters
- **Membership**: Subscription with plan, tier, status
- **Benefit**: Configurable perk with tier requirement

### Services
- **MembershipService**: Subscribe, upgrade, cancel, auto-tier
- **UserService**: User management, order tracking
- **BenefitService**: Benefit configuration

### Enums
- **MembershipPlan**: MONTHLY, QUARTERLY, YEARLY
- **MembershipTier**: SILVER, GOLD, PLATINUM
- **MembershipStatus**: ACTIVE, EXPIRED, CANCELLED

## 🎯 API Methods (Controller)

```java
// View options
getAvailablePlans()
getAvailableTiers()

// User operations
subscribe(userId, plan, tier)
upgradePlan(userId, newPlan)
changeTier(userId, newTier)
cancelMembership(userId)

// Query
getCurrentMembership(userId)
getUserBenefits(userId)
getUser(userId)

// Order processing
recordOrder(userId, orderValue)  // Triggers auto-upgrade
```

## 🔄 Tier Upgrade Logic

### OrderBasedTierStrategy
- **Silver**: Default
- **Gold**: 10+ orders OR $5000+ monthly
- **Platinum**: 25+ orders OR $15000+ monthly

### CohortBasedTierStrategy
- **VIP/ENTERPRISE** → Platinum
- **PREMIUM** → Gold
- **Others** → OrderBasedTierStrategy

## 📝 Extension Examples

### Add New Strategy
```java
public class MyStrategy implements TierUpgradeStrategy {
    public MembershipTier calculateTier(User user) {
        // Your logic
    }
}
membershipService.setTierStrategy(new MyStrategy());
```

### Add New Observer
```java
public class MyObserver implements MembershipObserver {
    public void onMembershipCreated(User u, Membership m) {
        // Your logic
    }
    // ... other methods
}
membershipService.addObserver(new MyObserver());
```

### Add New Benefit
```java
Benefit b = new BenefitBuilder()
    .withName("Name")
    .withDescription("Description")
    .withRequiredTier(MembershipTier.GOLD)
    .build();
benefitService.addBenefit(b);
```

## 🎤 Interview One-Liners

**Q: Why ConcurrentHashMap?**  
A: Lock striping allows concurrent reads/writes without blocking entire map.

**Q: Why AtomicInteger?**  
A: Lock-free CAS operations, faster than synchronized blocks for counters.

**Q: Why Strategy Pattern?**  
A: Runtime algorithm switching, easy to A/B test tier calculations.

**Q: Why Observer Pattern?**  
A: Decouples events from handlers, easy to add audit/email/analytics.

**Q: How to add persistence?**  
A: Replace ConcurrentHashMap with DAO layer, inject repository interfaces.

**Q: How to handle expiry?**  
A: ScheduledExecutorService runs daily, checks expiryDate, updates status.

## 📈 Demo Flow

1. **Plans & Tiers** → Display available options
2. **Subscribe** → Alice (Monthly/Silver), Bob (Quarterly/Gold)
3. **Benefits** → Show tier-based benefits
4. **Auto-Upgrade** → Alice: 12 orders → Gold, 27 orders → Platinum
5. **Cohort** → Charlie (VIP) → Auto Platinum
6. **Plan Upgrade** → Alice: Monthly → Yearly
7. **Tier Change** → Bob: Gold → Platinum
8. **Concurrency** → Multi-threaded order processing
9. **Cancel** → Bob cancels membership

## 🏆 Key Metrics

- **19 Java files** across 8 packages
- **4 design patterns** implemented
- **5 SOLID principles** demonstrated
- **3 concurrency mechanisms** + ExecutorService
- **9 demo scenarios** in Driver
- **100% functional** - compiles and runs

## 📚 Documentation Files

- `README.md` - Main documentation with talking points
- `DESIGN.md` - Architecture diagrams and data flow
- `INTERVIEW_GUIDE.md` - Interview preparation guide
- `PROJECT_SUMMARY.txt` - Complete project overview
- `QUICK_REFERENCE.md` - This file

---

**Pro Tip**: Run `./run.sh` before the interview to verify everything works!
