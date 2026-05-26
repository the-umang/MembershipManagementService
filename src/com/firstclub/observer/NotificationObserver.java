package com.firstclub.observer;

import com.firstclub.model.Membership;
import com.firstclub.model.User;

public class NotificationObserver implements MembershipObserver {
    
    @Override
    public void onMembershipCreated(User user, Membership membership) {
        System.out.println("[NOTIFICATION] Welcome " + user.getName() + "! Your " + 
                         membership.getPlan().getDisplayName() + " membership is now active.");
    }
    
    @Override
    public void onPlanUpgraded(User user, Membership membership) {
        System.out.println("[NOTIFICATION] Congratulations " + user.getName() + "! Your membership has been upgraded to " + 
                         membership.getPlan().getDisplayName());
    }
    
    @Override
    public void onMembershipCancelled(User user, Membership membership) {
        System.out.println("[NOTIFICATION] Sorry to see you go, " + user.getName() + ". Your membership has been cancelled.");
    }
    
    @Override
    public void onTierUpgraded(User user, Membership membership) {
        System.out.println("[NOTIFICATION] Great news " + user.getName() + "! You've been upgraded to " + 
                         membership.getTier().getDisplayName() + " tier!");
    }
}
