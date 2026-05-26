package com.firstclub.service;

import com.firstclub.factory.MembershipFactory;
import com.firstclub.model.*;
import com.firstclub.observer.MembershipObserver;
import com.firstclub.strategy.TierUpgradeStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

// Single Responsibility: Handles membership operations
// Open/Closed: Open for extension via strategies and observers
public class MembershipService {
    private final ConcurrentHashMap<String, Membership> memberships;
    private final CopyOnWriteArrayList<MembershipObserver> observers;
    private TierUpgradeStrategy tierStrategy;

    public MembershipService(TierUpgradeStrategy tierStrategy) {
        if (tierStrategy == null) {
            throw new IllegalArgumentException("TierUpgradeStrategy cannot be null");
        }
        this.memberships = new ConcurrentHashMap<>();
        this.observers = new CopyOnWriteArrayList<>();
        this.tierStrategy = tierStrategy;
    }

    // Dependency Inversion: Depends on abstraction (TierUpgradeStrategy)
    public void setTierStrategy(TierUpgradeStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("TierUpgradeStrategy cannot be null");
        }
        this.tierStrategy = strategy;
    }

    public void addObserver(MembershipObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(MembershipObserver observer) {
        observers.remove(observer);
    }

    public Membership subscribe(User user, MembershipPlan plan, MembershipTier tier) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (plan == null) {
            throw new IllegalArgumentException("MembershipPlan cannot be null");
        }
        if (tier == null) {
            throw new IllegalArgumentException("MembershipTier cannot be null");
        }
        if (user.getCurrentMembership() != null && user.getCurrentMembership().isActive()) {
            throw new IllegalStateException("User already has an active membership");
        }

        Membership membership = MembershipFactory.createMembership(user.getUserId(), plan, tier);
        memberships.put(membership.getMembershipId(), membership);
        user.setCurrentMembership(membership);

        notifyObservers(observer -> observer.onMembershipCreated(user, membership));
        return membership;
    }

    public Membership upgradePlan(User user, MembershipPlan newPlan) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (newPlan == null) {
            throw new IllegalArgumentException("MembershipPlan cannot be null");
        }
        Membership current = user.getCurrentMembership();
        if (current == null || !current.isActive()) {
            throw new IllegalStateException("No active membership to upgrade");
        }

        current.setPlan(newPlan);
        current.setExpiryDate(LocalDateTime.now().plusDays(newPlan.getDurationDays()));

        notifyObservers(observer -> observer.onPlanUpgraded(user, current));
        return current;
    }

    public Membership changeTier(User user, MembershipTier newTier) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (newTier == null) {
            throw new IllegalArgumentException("MembershipTier cannot be null");
        }
        Membership current = user.getCurrentMembership();
        if (current == null || !current.isActive()) {
            throw new IllegalStateException("No active membership to change tier");
        }

        current.setTier(newTier);
        notifyObservers(observer -> observer.onTierUpgraded(user, current));
        return current;
    }

    public void autoUpgradeTier(User user) {
        Membership current = user.getCurrentMembership();
        if (current == null || !current.isActive()) {
            return;
        }

        MembershipTier calculatedTier = tierStrategy.calculateTier(user);
        if (calculatedTier.ordinal() > current.getTier().ordinal()) {
            changeTier(user, calculatedTier);
        }
    }

    public void cancelMembership(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        Membership current = user.getCurrentMembership();
        if (current == null) {
            throw new IllegalStateException("No membership to cancel");
        }

        current.setStatus(MembershipStatus.CANCELLED);
        notifyObservers(observer -> observer.onMembershipCancelled(user, current));
    }

    public List<MembershipPlan> getAvailablePlans() {
        return List.of(MembershipPlan.values());
    }

    public List<MembershipTier> getAvailableTiers() {
        return List.of(MembershipTier.values());
    }

    private void notifyObservers(ObserverAction action) {
        for (MembershipObserver observer : observers) {
            action.execute(observer);
        }
    }

    @FunctionalInterface
    private interface ObserverAction {
        void execute(MembershipObserver observer);
    }
}
