package com.firstclub.builder;

import com.firstclub.model.Benefit;
import com.firstclub.model.MembershipTier;

// Builder Pattern: Fluent API for creating benefits
public class BenefitBuilder {
    private String name;
    private String description;
    private MembershipTier requiredTier;
    
    public BenefitBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    public BenefitBuilder withDescription(String description) {
        this.description = description;
        return this;
    }
    
    public BenefitBuilder withRequiredTier(MembershipTier tier) {
        this.requiredTier = tier;
        return this;
    }
    
    public Benefit build() {
        if (name == null || description == null || requiredTier == null) {
            throw new IllegalStateException("All fields must be set before building");
        }
        return new Benefit(name, description, requiredTier);
    }
}
