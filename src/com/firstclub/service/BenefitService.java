package com.firstclub.service;

import com.firstclub.builder.BenefitBuilder;
import com.firstclub.model.Benefit;
import com.firstclub.model.Membership;
import com.firstclub.model.MembershipTier;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

// Single Responsibility: Manages benefits
public class BenefitService {
    private final CopyOnWriteArrayList<Benefit> benefits;

    public BenefitService() {
        this.benefits = new CopyOnWriteArrayList<>();
        initializeDefaultBenefits();
    }

    private void initializeDefaultBenefits() {
        benefits.add(new BenefitBuilder()
                .withName("Free Delivery")
                .withDescription("Free delivery on all orders")
                .withRequiredTier(MembershipTier.SILVER)
                .build());

        benefits.add(new BenefitBuilder()
                .withName("Extra Discount")
                .withDescription("5% extra discount on selected items")
                .withRequiredTier(MembershipTier.SILVER)
                .build());

        benefits.add(new BenefitBuilder()
                .withName("Exclusive Deals")
                .withDescription("Access to exclusive deals and early sales")
                .withRequiredTier(MembershipTier.GOLD)
                .build());

        benefits.add(new BenefitBuilder()
                .withName("Priority Support")
                .withDescription("24/7 priority customer support")
                .withRequiredTier(MembershipTier.GOLD)
                .build());

        benefits.add(new BenefitBuilder()
                .withName("VIP Access")
                .withDescription("VIP access to new product launches")
                .withRequiredTier(MembershipTier.PLATINUM)
                .build());

        benefits.add(new BenefitBuilder()
                .withName("Premium Discount")
                .withDescription("15% discount on all purchases")
                .withRequiredTier(MembershipTier.PLATINUM)
                .build());
    }

    public void addBenefit(Benefit benefit) {
        if (benefit == null) {
            throw new IllegalArgumentException("Benefit cannot be null");
        }
        benefits.add(benefit);
    }

    public List<Benefit> getBenefitsForTier(MembershipTier tier) {
        if (tier == null) {
            return new ArrayList<>();
        }
        return benefits.stream()
                .filter(b -> b.getRequiredTier().ordinal() <= tier.ordinal())
                .collect(Collectors.toList());
    }

    public List<Benefit> getBenefitsForMembership(Membership membership) {
        if (membership == null || !membership.isActive()) {
            return new ArrayList<>();
        }
        return getBenefitsForTier(membership.getTier());
    }
}
