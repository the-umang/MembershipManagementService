package com.firstclub.model;

public class Benefit {
    private final String name;
    private final String description;
    private final MembershipTier requiredTier;

    public Benefit(String name, String description, MembershipTier requiredTier) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (requiredTier == null) {
            throw new IllegalArgumentException("RequiredTier cannot be null");
        }
        this.name = name;
        this.description = description;
        this.requiredTier = requiredTier;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public MembershipTier getRequiredTier() {
        return requiredTier;
    }

    @Override
    public String toString() {
        return name + " - " + description + " (Required: " + requiredTier.getDisplayName() + ")";
    }
}
