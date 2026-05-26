package com.firstclub.strategy;

import com.firstclub.model.MembershipTier;
import com.firstclub.model.User;

// Strategy Pattern: Different strategies for tier upgrades
public interface TierUpgradeStrategy {
    MembershipTier calculateTier(User user);
}
