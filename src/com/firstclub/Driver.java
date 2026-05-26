package com.firstclub;

import com.firstclub.controller.MembershipController;
import com.firstclub.model.*;
import com.firstclub.observer.AnalyticsObserver;
import com.firstclub.observer.NotificationObserver;
import com.firstclub.service.BenefitService;
import com.firstclub.service.MembershipService;
import com.firstclub.service.UserService;
import com.firstclub.strategy.CohortBasedTierStrategy;
import com.firstclub.strategy.OrderBasedTierStrategy;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Driver {
    
    public static void main(String[] args) {
        System.out.println("=== FirstClub Membership Management System ===\n");
        
        // Initialize services with dependency injection
        UserService userService = new UserService();
        MembershipService membershipService = new MembershipService(new OrderBasedTierStrategy());
        BenefitService benefitService = new BenefitService();
        
        // Add observers (Observer Pattern)
        membershipService.addObserver(new NotificationObserver());
        membershipService.addObserver(new AnalyticsObserver());
        
        // Initialize controller
        MembershipController controller = new MembershipController(
            membershipService, userService, benefitService
        );
        
        System.out.println("--- Demo 1: View Available Plans and Tiers ---");
        displayPlansAndTiers(controller);
        
        System.out.println("\n--- Demo 2: User Registration and Subscription ---");
        User alice = userService.createUser("Alice Johnson", "alice@example.com", "STANDARD");
        User bob = userService.createUser("Bob Smith", "bob@example.com", "PREMIUM");
        User charlie = userService.createUser("Charlie Brown", "charlie@example.com", "VIP");
        
        System.out.println("Created users: Alice, Bob, Charlie\n");
        
        // Subscribe users to different plans
        System.out.println("Alice subscribes to Monthly plan with Silver tier:");
        Membership aliceMembership = controller.subscribe(alice.getUserId(), MembershipPlan.MONTHLY, MembershipTier.SILVER);
        System.out.println("  " + aliceMembership + "\n");
        
        System.out.println("Bob subscribes to Quarterly plan with Gold tier:");
        Membership bobMembership = controller.subscribe(bob.getUserId(), MembershipPlan.QUARTERLY, MembershipTier.GOLD);
        System.out.println("  " + bobMembership + "\n");
        
        System.out.println("--- Demo 3: View User Benefits ---");
        displayUserBenefits(controller, alice);
        displayUserBenefits(controller, bob);
        
        System.out.println("\n--- Demo 4: Order Processing and Auto Tier Upgrade ---");
        System.out.println("Alice places 12 orders...");
        for (int i = 0; i < 12; i++) {
            controller.recordOrder(alice.getUserId(), 500);
        }
        System.out.println("Alice's stats: " + controller.getUser(alice.getUserId()));
        System.out.println("Alice's membership: " + controller.getCurrentMembership(alice.getUserId()) + "\n");
        
        System.out.println("Alice places 15 more orders (total 27)...");
        for (int i = 0; i < 15; i++) {
            controller.recordOrder(alice.getUserId(), 600);
        }
        System.out.println("Alice's stats: " + controller.getUser(alice.getUserId()));
        System.out.println("Alice's membership: " + controller.getCurrentMembership(alice.getUserId()) + "\n");
        
        System.out.println("--- Demo 5: Cohort-Based Tier Strategy ---");
        membershipService.setTierStrategy(new CohortBasedTierStrategy(new OrderBasedTierStrategy()));
        
        System.out.println("Charlie (VIP cohort) subscribes to Monthly plan:");
        Membership charlieMembership = controller.subscribe(charlie.getUserId(), MembershipPlan.MONTHLY, MembershipTier.SILVER);
        System.out.println("  " + charlieMembership);
        System.out.println("Charlie gets auto-upgraded based on VIP cohort...");
        membershipService.autoUpgradeTier(charlie);
        System.out.println("  " + controller.getCurrentMembership(charlie.getUserId()) + "\n");
        
        displayUserBenefits(controller, charlie);
        
        System.out.println("\n--- Demo 6: Plan Upgrade ---");
        System.out.println("Alice upgrades from Monthly to Yearly:");
        Membership upgraded = controller.upgradePlan(alice.getUserId(), MembershipPlan.YEARLY);
        System.out.println("  " + upgraded + "\n");
        
        System.out.println("--- Demo 7: Manual Tier Change ---");
        System.out.println("Bob manually upgrades to Platinum tier:");
        Membership tierChanged = controller.changeTier(bob.getUserId(), MembershipTier.PLATINUM);
        System.out.println("  " + tierChanged + "\n");
        displayUserBenefits(controller, bob);
        
        System.out.println("\n--- Demo 8: Concurrent Order Processing ---");
        demonstrateConcurrency(controller, alice, bob, charlie);
        
        System.out.println("\n--- Demo 9: Membership Cancellation ---");
        System.out.println("Bob cancels his membership:");
        controller.cancelMembership(bob.getUserId());
        System.out.println("  " + controller.getCurrentMembership(bob.getUserId()) + "\n");
        
        System.out.println("=== Demo Complete ===");
    }
    
    private static void displayPlansAndTiers(MembershipController controller) {
        System.out.println("Available Plans:");
        for (MembershipPlan plan : controller.getAvailablePlans()) {
            System.out.println("  - " + plan);
        }
        
        System.out.println("\nAvailable Tiers:");
        for (MembershipTier tier : controller.getAvailableTiers()) {
            System.out.println("  - " + tier);
        }
    }
    
    private static void displayUserBenefits(MembershipController controller, User user) {
        System.out.println("\n" + user.getName() + "'s Benefits:");
        List<Benefit> benefits = controller.getUserBenefits(user.getUserId());
        if (benefits.isEmpty()) {
            System.out.println("  No active membership benefits");
        } else {
            for (Benefit benefit : benefits) {
                System.out.println("  ✓ " + benefit);
            }
        }
    }
    
    private static void demonstrateConcurrency(MembershipController controller, User... users) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        System.out.println("Processing orders concurrently for multiple users...");
        
        for (User user : users) {
            executor.submit(() -> {
                for (int i = 0; i < 5; i++) {
                    controller.recordOrder(user.getUserId(), 300 + (int)(Math.random() * 200));
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println("  [Thread-" + Thread.currentThread().getId() + "] Processed 5 orders for " + user.getName());
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\nFinal user stats:");
        for (User user : users) {
            System.out.println("  " + user.getName() + ": " + user.getTotalOrders() + " orders, $" + 
                             user.getMonthlyOrderValue() + " monthly value");
        }
    }
}
