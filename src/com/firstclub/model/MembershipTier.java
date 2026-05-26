package com.firstclub.model;

public enum MembershipTier {
    SILVER("Silver", 5, 0, 0),
    GOLD("Gold", 10, 10, 5000),
    PLATINUM("Platinum", 15, 25, 15000);

    private final String displayName;
    private final int discountPercentage;
    private final int minOrders;
    private final int minMonthlyValue;

    MembershipTier(String displayName, int discountPercentage, int minOrders, int minMonthlyValue) {
        this.displayName = displayName;
        this.discountPercentage = discountPercentage;
        this.minOrders = minOrders;
        this.minMonthlyValue = minMonthlyValue;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public int getMinOrders() {
        return minOrders;
    }

    public int getMinMonthlyValue() {
        return minMonthlyValue;
    }

    @Override
    public String toString() {
        return displayName + " (Discount: " + discountPercentage + "%)";
    }
}
