# Membership Management System

A tiered membership management system for FirstClub with subscription plans, automatic upgrades, and configurable benefits.

## Getting Started

```bash
./compile.sh
./run.sh
```

## Features

- Multiple subscription plans (Monthly, Quarterly, Yearly)
- Three membership tiers: Silver, Gold, Platinum
- Automatic tier upgrades based on user activity
- Configurable benefits per tier
- Thread-safe for concurrent operations

## Architecture

The system follows a layered architecture:

```
Driver → Controller → Service → Model
```

### Main Components

**Services**
- `MembershipService` - Handles subscriptions, upgrades, and cancellations
- `UserService` - Manages user data and order tracking
- `BenefitService` - Configures and retrieves membership benefits

**Models**
- `User` - User information with order metrics
- `Membership` - Subscription details and status
- `Benefit` - Membership perks configuration

## How It Works

### Subscription Plans

| Plan | Price | Duration |
|------|-------|----------|
| Monthly | $99 | 30 days |
| Quarterly | $249 | 90 days |
| Yearly | $899 | 365 days |

### Membership Tiers

**Silver** (Default)
- 5% discount
- Free delivery
- Basic benefits

**Gold** (10+ orders OR $5000+ monthly spend)
- 10% discount
- Exclusive deals
- Priority support

**Platinum** (25+ orders OR $15000+ monthly spend)
- 15% discount
- VIP access
- Premium benefits

### Tier Upgrades

Users are automatically upgraded based on:
- Total number of orders
- Monthly order value
- User cohort (VIP, Premium, etc.)

## API Usage

```java
// Subscribe a user
controller.subscribe(userId, MembershipPlan.MONTHLY, MembershipTier.SILVER);

// Record an order (triggers auto-upgrade check)
controller.recordOrder(userId, orderValue);

// Upgrade plan
controller.upgradePlan(userId, MembershipPlan.YEARLY);

// Get user benefits
List<Benefit> benefits = controller.getUserBenefits(userId);

// Cancel membership
controller.cancelMembership(userId);
```

## Project Structure

```
src/com/firstclub/
├── Driver.java              # Main entry point
├── controller/              # API layer
├── service/                 # Business logic
├── model/                   # Domain objects
├── factory/                 # Object creation
├── builder/                 # Benefit builder
├── strategy/                # Tier calculation strategies
└── observer/                # Event notifications
```

## Concurrency

The system handles concurrent operations using:
- `ConcurrentHashMap` for thread-safe storage
- `AtomicInteger` for order counters
- `CopyOnWriteArrayList` for observer lists

## Extensibility

**Adding a new tier strategy:**
```java
public class CustomStrategy implements TierUpgradeStrategy {
    public MembershipTier calculateTier(User user) {
        // Your logic here
    }
}
```

**Adding a new observer:**
```java
public class EmailObserver implements MembershipObserver {
    public void onMembershipCreated(User user, Membership membership) {
        // Send email
    }
    // ... other methods
}
```

## Requirements

- Java 11 or higher
- No external dependencies

## Notes

This is a plain Java implementation without Maven/Gradle. All test data is hardcoded in `Driver.java` for simplicity.
