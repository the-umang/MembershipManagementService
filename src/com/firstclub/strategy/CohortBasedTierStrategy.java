package com.firstclub.strategy;

import com.firstclub.model.MembershipTier;
import com.firstclub.model.User;

public class CohortBasedTierStrategy implements TierUpgradeStrategy {
    private final TierUpgradeStrategy fallbackStrategy;
    
    public CohortBasedTierStrategy(TierUpgradeStrategy fallbackStrategy) {
        if (fallbackStrategy == null) {
            throw new IllegalArgumentException("Fallback strategy cannot be null");
        }
        this.fallbackStrategy = fallbackStrategy;
    }
    
    @Override
    public MembershipTier calculateTier(User user) {
        String cohort = user.getCohort();
        
        // Premium cohorts get automatic tier boost
        if ("VIP".equalsIgnoreCase(cohort) || "ENTERPRISE".equalsIgnoreCase(cohort)) {
            return MembershipTier.PLATINUM;
        }
        
        if ("PREMIUM".equalsIgnoreCase(cohort)) {
            return MembershipTier.GOLD;
        }
        
        // Fall back to injected strategy
        return fallbackStrategy.calculateTier(user);
    }
}
