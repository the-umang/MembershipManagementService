package com.firstclub.observer;

import com.firstclub.model.Membership;
import com.firstclub.model.User;

// Observer Pattern: Observers get notified of membership changes
public interface MembershipObserver {
    void onMembershipCreated(User user, Membership membership);
    void onPlanUpgraded(User user, Membership membership);
    void onMembershipCancelled(User user, Membership membership);
    void onTierUpgraded(User user, Membership membership);
}
