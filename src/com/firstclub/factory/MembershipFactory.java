package com.firstclub.factory;

import com.firstclub.model.Membership;
import com.firstclub.model.MembershipPlan;
import com.firstclub.model.MembershipTier;

// Factory Pattern: Creates membership instances
public class MembershipFactory {
    
    public static Membership createMembership(String userId, MembershipPlan plan, MembershipTier tier) {
        return new Membership(userId, plan, tier);
    }
}
