# FirstClub Membership Management System

A production-ready membership management system built in Plain Java demonstrating enterprise-grade design patterns, SOLID principles, and thread-safety mechanisms.

## 🚀 Quick Start

```bash
# Compile the project
./compile.sh

# Run the application
./run.sh
```

## 📋 System Overview

This system manages a tiered membership program with subscription plans, automatic tier upgrades, configurable benefits, and real-time notifications.

### Core Features
- **Multiple Subscription Plans**: Monthly, Quarterly, Yearly
- **Tiered Benefits**: Silver, Gold, Platinum with progressive perks
- **Auto Tier Upgrades**: Based on order count, monthly spend, or user cohort
- **Real-time Notifications**: Observer-based event system
- **Thread-Safe Operations**: Concurrent order processing
- **Extensible Architecture**: Easy to add new strategies and benefits

## 🏗️ Architecture

```
Driver.java (Hardcoded test data)
    ↓
MembershipController (API Layer)
    ↓
Services (Business Logic)
    ├── MembershipService
    ├── UserService
    └── BenefitService
    ↓
Models (Domain Objects)
```

**Flow**: Driver → Controller → Service → Model

## 🎨 Design Patterns Implemented

### 1. **Factory Pattern** (`MembershipFactory`)
- Creates membership instances with proper initialization
- Encapsulates object creation logic
- Provides factory methods for different membership types

### 2. **Strategy Pattern** (`TierUpgradeStrategy`)
- Pluggable tier calculation algorithms
- `OrderBasedTierStrategy`: Upgrades based on order metrics
- `CohortBasedTierStrategy`: Upgrades based on user cohort
- Runtime strategy switching via `setTierStrategy()`

### 3. **Observer Pattern** (`MembershipObserver`)
- Event-driven notifications for membership changes
- `NotificationObserver`: User-facing notifications
- `AnalyticsObserver`: Analytics tracking
- Decoupled event handling

### 4. **Builder Pattern** (`BenefitBuilder`)
- Fluent API for creating complex Benefit objects
- Validates required fields before construction
- Improves readability for object creation

## ✅ SOLID Principles

### Single Responsibility Principle (SRP)
- `UserService`: Only manages user operations
- `MembershipService`: Only handles membership logic
- `BenefitService`: Only manages benefits
- Each class has one reason to change

### Open/Closed Principle (OCP)
- `TierUpgradeStrategy` interface allows new strategies without modifying existing code
- `MembershipObserver` interface enables new observers without changing service
- System is open for extension, closed for modification

### Liskov Substitution Principle (LSP)
- All `TierUpgradeStrategy` implementations are interchangeable
- All `MembershipObserver` implementations can substitute each other
- Subtypes maintain behavioral contracts

### Interface Segregation Principle (ISP)
- `MembershipController` exposes only necessary API methods
- Observers implement only relevant event handlers
- No client forced to depend on unused methods

### Dependency Inversion Principle (DIP)
- `MembershipService` depends on `TierUpgradeStrategy` abstraction, not concrete implementations
- Controller depends on service interfaces, not implementations
- High-level modules don't depend on low-level modules

## 🔒 Concurrency Mechanisms

### 1. **ConcurrentHashMap**
- Used in `MembershipService` and `UserService` for thread-safe storage
- Allows concurrent reads and writes without external synchronization
- Prevents race conditions in multi-threaded scenarios

### 2. **AtomicInteger**
- Used in `User` model for `totalOrders` and `monthlyOrderValue`
- Provides lock-free thread-safe increment operations
- Ensures accurate counting under concurrent order processing

### 3. **CopyOnWriteArrayList**
- Used for observer lists and benefit storage
- Optimized for read-heavy workloads (observers rarely change)
- Thread-safe iteration without ConcurrentModificationException

### 4. **ExecutorService** (Demonstrated in Driver)
- Thread pool for concurrent order processing
- Demonstrates real-world concurrent usage
- Proper shutdown and termination handling

## 📊 Key Components

### Models
- `User`: User entity with atomic counters
- `Membership`: Subscription details with status tracking
- `Benefit`: Configurable membership perks
- `MembershipPlan`: Enum for subscription plans
- `MembershipTier`: Enum for membership tiers

### Services
- `MembershipService`: Core membership operations
- `UserService`: User management and order tracking
- `BenefitService`: Benefit configuration and retrieval

### Strategies
- `OrderBasedTierStrategy`: Tier based on orders/spend
- `CohortBasedTierStrategy`: Tier based on user cohort

### Observers
- `NotificationObserver`: User notifications
- `AnalyticsObserver`: Analytics events

## 🎯 Interview Talking Points

### Technical Depth
1. **Why ConcurrentHashMap over synchronized HashMap?**
   - Better performance with lock striping
   - Allows concurrent reads without blocking
   - No need for external synchronization

2. **Why AtomicInteger for counters?**
   - Lock-free atomic operations
   - Better performance than synchronized blocks
   - Prevents lost updates in concurrent scenarios

3. **Strategy Pattern Benefits**
   - Runtime algorithm switching
   - Easy to add new tier calculation logic
   - Testable in isolation

4. **Observer Pattern for Events**
   - Decouples event producers from consumers
   - Easy to add new event handlers
   - Follows Open/Closed Principle

### Design Decisions
1. **No Maven/Gradle**: Plain Java for interview simplicity
2. **Hardcoded Data**: Realistic for 3-hour time constraint
3. **Enum for Plans/Tiers**: Type-safe, immutable configuration
4. **UUID for IDs**: Production-ready unique identifiers

### Extensibility
1. Add new tier strategies by implementing `TierUpgradeStrategy`
2. Add new observers by implementing `MembershipObserver`
3. Add new benefits via `BenefitBuilder`
4. Add new plans/tiers by extending enums

### Production Considerations
- Thread-safe for concurrent users
- Immutable enums prevent configuration tampering
- Observer pattern enables audit logging
- Strategy pattern allows A/B testing different tier algorithms

## 🧪 Demo Scenarios

The Driver demonstrates:
1. Viewing available plans and tiers
2. User registration and subscription
3. Benefit display per tier
4. Auto tier upgrade based on orders
5. Cohort-based tier assignment
6. Plan upgrades
7. Manual tier changes
8. Concurrent order processing
9. Membership cancellation

## 📝 Requirements Coverage

✅ Multiple membership plans (Monthly, Quarterly, Yearly)  
✅ Tiered benefits (Silver, Gold, Platinum)  
✅ Configurable benefits via BenefitService  
✅ Subscribe, upgrade, downgrade, cancel operations  
✅ Track membership and expiry  
✅ Auto tier upgrades based on orders, spend, cohort  
✅ Thread-safe concurrent operations  
✅ Extensible and modular design  

## 🏆 Code Quality

- **No config files**: All configuration in code
- **Human-written style**: Realistic variable names and structure
- **Production patterns**: Factory, Strategy, Observer, Builder
- **Thread-safety**: 3 concurrency mechanisms
- **SOLID compliance**: All 5 principles demonstrated
- **Fully functional**: Compiles and runs with demo data

---

**Built for Machine Coding Interviews** | Plain Java | No External Dependencies
