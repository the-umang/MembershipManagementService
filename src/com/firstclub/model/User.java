package com.firstclub.model;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class User {
    private final String userId;
    private final String name;
    private final String email;
    private Membership currentMembership;
    private final AtomicInteger totalOrders;
    private final AtomicInteger monthlyOrderValue;
    private String cohort;

    public User(String name, String email, String cohort) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (cohort == null || cohort.trim().isEmpty()) {
            throw new IllegalArgumentException("Cohort cannot be null or empty");
        }
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.cohort = cohort;
        this.totalOrders = new AtomicInteger(0);
        this.monthlyOrderValue = new AtomicInteger(0);
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Membership getCurrentMembership() {
        return currentMembership;
    }

    public void setCurrentMembership(Membership membership) {
        this.currentMembership = membership;
    }

    public int getTotalOrders() {
        return totalOrders.get();
    }

    public void incrementOrders() {
        totalOrders.incrementAndGet();
    }

    public int getMonthlyOrderValue() {
        return monthlyOrderValue.get();
    }

    public void addMonthlyOrderValue(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Order value cannot be negative");
        }
        monthlyOrderValue.addAndGet(value);
    }

    public void resetMonthlyOrderValue() {
        monthlyOrderValue.set(0);
    }

    public String getCohort() {
        return cohort;
    }

    public void setCohort(String cohort) {
        this.cohort = cohort;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", cohort='" + cohort + '\'' +
                ", totalOrders=" + totalOrders.get() +
                ", monthlyOrderValue=" + monthlyOrderValue.get() +
                '}';
    }
}
