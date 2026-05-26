package com.firstclub.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Membership {
    private final String membershipId;
    private final String userId;
    private MembershipPlan plan;
    private MembershipTier tier;
    private final LocalDateTime startDate;
    private LocalDateTime expiryDate;
    private MembershipStatus status;

    public Membership(String userId, MembershipPlan plan, MembershipTier tier) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("UserId cannot be null or empty");
        }
        if (plan == null) {
            throw new IllegalArgumentException("MembershipPlan cannot be null");
        }
        if (tier == null) {
            throw new IllegalArgumentException("MembershipTier cannot be null");
        }
        this.membershipId = UUID.randomUUID().toString();
        this.userId = userId;
        this.plan = plan;
        this.tier = tier;
        this.startDate = LocalDateTime.now();
        this.expiryDate = startDate.plusDays(plan.getDurationDays());
        this.status = MembershipStatus.ACTIVE;
    }

    public String getMembershipId() {
        return membershipId;
    }

    public String getUserId() {
        return userId;
    }

    public MembershipPlan getPlan() {
        return plan;
    }

    public void setPlan(MembershipPlan plan) {
        if (plan == null) {
            throw new IllegalArgumentException("MembershipPlan cannot be null");
        }
        this.plan = plan;
    }

    public MembershipTier getTier() {
        return tier;
    }

    public void setTier(MembershipTier tier) {
        if (tier == null) {
            throw new IllegalArgumentException("MembershipTier cannot be null");
        }
        this.tier = tier;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        if (expiryDate == null) {
            throw new IllegalArgumentException("ExpiryDate cannot be null");
        }
        this.expiryDate = expiryDate;
    }

    public MembershipStatus getStatus() {
        return status;
    }

    public void setStatus(MembershipStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("MembershipStatus cannot be null");
        }
        this.status = status;
    }

    public boolean isActive() {
        return status == MembershipStatus.ACTIVE && LocalDateTime.now().isBefore(expiryDate);
    }

    @Override
    public String toString() {
        return "Membership{" +
                "membershipId='" + membershipId + '\'' +
                ", plan=" + plan.getDisplayName() +
                ", tier=" + tier.getDisplayName() +
                ", status=" + status +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
