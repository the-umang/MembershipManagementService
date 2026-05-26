package com.firstclub.model;

public enum MembershipPlan {
    MONTHLY("Monthly", 99, 30),
    QUARTERLY("Quarterly", 249, 90),
    YEARLY("Yearly", 899, 365);

    private final String displayName;
    private final int price;
    private final int durationDays;

    MembershipPlan(String displayName, int price, int durationDays) {
        this.displayName = displayName;
        this.price = price;
        this.durationDays = durationDays;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPrice() {
        return price;
    }

    public int getDurationDays() {
        return durationDays;
    }

    @Override
    public String toString() {
        return displayName + " - $" + price + " (" + durationDays + " days)";
    }
}
