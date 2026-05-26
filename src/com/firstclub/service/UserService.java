package com.firstclub.service;

import com.firstclub.model.User;

import java.util.concurrent.ConcurrentHashMap;

// Single Responsibility: Manages user operations
public class UserService {
    private final ConcurrentHashMap<String, User> users;

    public UserService() {
        this.users = new ConcurrentHashMap<>();
    }

    public User createUser(String name, String email, String cohort) {
        User user = new User(name, email, cohort);
        users.put(user.getUserId(), user);
        return user;
    }

    public User getUser(String userId) {
        return users.get(userId);
    }

    public void recordOrder(String userId, int orderValue) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("UserId cannot be null or empty");
        }
        if (orderValue < 0) {
            throw new IllegalArgumentException("Order value cannot be negative");
        }
        User user = users.get(userId);
        if (user != null) {
            user.incrementOrders();
            user.addMonthlyOrderValue(orderValue);
        }
    }
}
