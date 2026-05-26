package com.firstclub.observer;

import com.firstclub.model.Membership;
import com.firstclub.model.User;

public class AnalyticsObserver implements MembershipObserver {
    
    @Override
    public void onMembershipCreated(User user, Membership membership) {
        System.out.println("[ANALYTICS] New subscription: Plan=" + membership.getPlan() + 
                         ", Tier=" + membership.getTier() + ", UserId=" + user.getUserId());
    }
    
    @Override
    public void onPlanUpgraded(User user, Membership membership) {
        System.out.println("[ANALYTICS] Membership upgraded: Plan=" + membership.getPlan() + 
                         ", UserId=" + user.getUserId());
    }
    
    @Override
    public void onMembershipCancelled(User user, Membership membership) {
        System.out.println("[ANALYTICS] Churn event: UserId=" + user.getUserId() + 
                         ", Plan=" + membership.getPlan());
    }
    
    @Override
    public void onTierUpgraded(User user, Membership membership) {
        System.out.println("[ANALYTICS] Tier upgrade: NewTier=" + membership.getTier() + 
                         ", UserId=" + user.getUserId());
    }
}
