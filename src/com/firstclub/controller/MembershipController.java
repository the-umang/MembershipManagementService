package com.firstclub.controller;

import com.firstclub.model.*;
import com.firstclub.service.BenefitService;
import com.firstclub.service.MembershipService;
import com.firstclub.service.UserService;

import java.util.List;

// Interface Segregation: Controller only exposes what clients need
public class MembershipController {
    private final MembershipService membershipService;
    private final UserService userService;
    private final BenefitService benefitService;

    public MembershipController(MembershipService membershipService, 
                               UserService userService, 
                               BenefitService benefitService) {
        this.membershipService = membershipService;
        this.userService = userService;
        this.benefitService = benefitService;
    }

    // API: Get all available plans
    public List<MembershipPlan> getAvailablePlans() {
        return membershipService.getAvailablePlans();
    }

    // API: Get all available tiers
    public List<MembershipTier> getAvailableTiers() {
        return membershipService.getAvailableTiers();
    }

    // API: Subscribe to a membership
    public Membership subscribe(String userId, MembershipPlan plan, MembershipTier tier) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return membershipService.subscribe(user, plan, tier);
    }

    // API: Upgrade membership plan
    public Membership upgradePlan(String userId, MembershipPlan newPlan) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return membershipService.upgradePlan(user, newPlan);
    }

    // API: Change membership tier
    public Membership changeTier(String userId, MembershipTier newTier) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return membershipService.changeTier(user, newTier);
    }

    // API: Cancel membership
    public void cancelMembership(String userId) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        membershipService.cancelMembership(user);
    }

    // API: Get current membership
    public Membership getCurrentMembership(String userId) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return user.getCurrentMembership();
    }

    // API: Get benefits for user
    public List<Benefit> getUserBenefits(String userId) {
        User user = userService.getUser(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        return benefitService.getBenefitsForMembership(user.getCurrentMembership());
    }

    // API: Record an order (triggers tier auto-upgrade)
    public void recordOrder(String userId, int orderValue) {
        userService.recordOrder(userId, orderValue);
        User user = userService.getUser(userId);
        if (user != null && user.getCurrentMembership() != null) {
            membershipService.autoUpgradeTier(user);
        }
    }

    // API: Get user details
    public User getUser(String userId) {
        return userService.getUser(userId);
    }
}
