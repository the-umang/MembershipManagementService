package com.firstclub.strategy;

import com.firstclub.model.MembershipTier;
import com.firstclub.model.User;

public class OrderBasedTierStrategy implements TierUpgradeStrategy {
    
    @Override
    public MembershipTier calculateTier(User user) {
        int totalOrders = user.getTotalOrders();
        int monthlyValue = user.getMonthlyOrderValue();
        
        // Platinum: 25+ orders OR 15000+ monthly value
        if (totalOrders >= MembershipTier.PLATINUM.getMinOrders() || 
            monthlyValue >= MembershipTier.PLATINUM.getMinMonthlyValue()) {
            return MembershipTier.PLATINUM;
        }
        
        // Gold: 10+ orders OR 5000+ monthly value
        if (totalOrders >= MembershipTier.GOLD.getMinOrders() || 
            monthlyValue >= MembershipTier.GOLD.getMinMonthlyValue()) {
            return MembershipTier.GOLD;
        }
        
        // Default: Silver
        return MembershipTier.SILVER;
    }
}
