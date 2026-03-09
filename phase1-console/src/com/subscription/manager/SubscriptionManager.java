package com.subscription.manager;

import com.subscription.model.Subscription;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class SubscriptionManager {
    private final ArrayList<Subscription> subscriptions;
    private final HashMap<Long, Subscription> subscriptionMap;
    private final AtomicLong idGenerator;

    public SubscriptionManager() {
        this.subscriptions = new ArrayList<>();
        this.subscriptionMap = new HashMap<>();
        this.idGenerator = new AtomicLong(1);
    }

    /**
     * Add a new subscription to the system
     * @return The created subscription with generated ID
     * @throws IllegalArgumentException if validation fails
     */
    public Subscription addSubscription(String subscriberName, String email, String planType,
                                       LocalDate startDate, LocalDate endDate, String status) {
        // Validate mandatory fields
        validateMandatoryFields(subscriberName, email, planType);
        
        // Validate plan type
        validatePlanType(planType);
        
        // Validate status
        validateStatus(status);

        // Generate ID and create subscription
        Long id = idGenerator.getAndIncrement();
        LocalDateTime createdDateTime = LocalDateTime.now();
        
        Subscription subscription = new Subscription(
            id, subscriberName, email, planType, startDate, endDate, status, createdDateTime
        );

        // Store in both data structures
        subscriptions.add(subscription);
        subscriptionMap.put(id, subscription);

        return subscription;
    }

    /**
     * Retrieve all subscriptions
     * @return List of all subscriptions
     */
    public List<Subscription> getAllSubscriptions() {
        return new ArrayList<>(subscriptions);
    }

    /**
     * Retrieve a subscription by ID
     * @param id The subscription ID
     * @return The subscription or null if not found
     */
    public Subscription getSubscriptionById(Long id) {
        return subscriptionMap.get(id);
    }

    /**
     * Update an existing subscription
     * @param id The subscription ID to update
     * @return true if updated successfully, false if not found
     * @throws IllegalArgumentException if validation fails
     */
    public boolean updateSubscription(Long id, String subscriberName, String email,
                                     String planType, LocalDate startDate, LocalDate endDate,
                                     String status) {
        Subscription subscription = subscriptionMap.get(id);
        
        if (subscription == null) {
            return false;
        }

        // Validate mandatory fields
        validateMandatoryFields(subscriberName, email, planType);
        
        // Validate plan type
        validatePlanType(planType);
        
        // Validate status
        validateStatus(status);

        // Update fields
        subscription.setSubscriberName(subscriberName);
        subscription.setEmail(email);
        subscription.setPlanType(planType);
        subscription.setSubscriptionStartDate(startDate);
        subscription.setSubscriptionEndDate(endDate);
        subscription.setSubscriptionStatus(status);

        return true;
    }

    /**
     * Delete a subscription by ID
     * @param id The subscription ID to delete
     * @return true if deleted successfully, false if not found
     */
    public boolean deleteSubscription(Long id) {
        Subscription subscription = subscriptionMap.remove(id);
        
        if (subscription == null) {
            return false;
        }

        subscriptions.remove(subscription);
        return true;
    }

    /**
     * Search subscriptions by subscriber name (case-insensitive)
     * @param searchTerm The search term
     * @return List of matching subscriptions
     */
    public List<Subscription> searchByName(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }

        String lowerSearchTerm = searchTerm.toLowerCase();
        
        return subscriptions.stream()
                .filter(sub -> sub.getSubscriberName().toLowerCase().contains(lowerSearchTerm))
                .collect(Collectors.toList());
    }

    /**
     * Filter subscriptions by status
     * @param status The status to filter by
     * @return List of subscriptions with matching status
     */
    public List<Subscription> filterByStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return subscriptions.stream()
                .filter(sub -> sub.getSubscriptionStatus().equals(status))
                .collect(Collectors.toList());
    }

    /**
     * Validate that mandatory fields are not empty
     * @throws IllegalArgumentException if any mandatory field is empty
     */
    public boolean validateMandatoryFields(String subscriberName, String email, String planType) {
        List<String> errors = new ArrayList<>();

        if (subscriberName == null || subscriberName.trim().isEmpty()) {
            errors.add("Subscriber name cannot be empty");
        }

        if (email == null || email.trim().isEmpty()) {
            errors.add("Email cannot be empty");
        }

        if (planType == null || planType.trim().isEmpty()) {
            errors.add("Plan type cannot be empty");
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException("Validation failed: " + String.join(", ", errors));
        }

        return true;
    }

    /**
     * Validate that plan type is one of the allowed values
     * @throws IllegalArgumentException if plan type is invalid
     */
    public boolean validatePlanType(String planType) {
        if (planType == null) {
            throw new IllegalArgumentException("Plan type cannot be null");
        }

        if (!planType.equals("Basic") && !planType.equals("Standard") && !planType.equals("Premium")) {
            throw new IllegalArgumentException("Plan type must be Basic, Standard, or Premium");
        }

        return true;
    }

    /**
     * Validate that status is one of the allowed values
     * @throws IllegalArgumentException if status is invalid
     */
    public boolean validateStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        if (!status.equals("Active") && !status.equals("Expired") && !status.equals("Cancelled")) {
            throw new IllegalArgumentException("Status must be Active, Expired, or Cancelled");
        }

        return true;
    }

    /**
     * Get the total number of subscriptions
     * @return The count of subscriptions
     */
    public int getSubscriptionCount() {
        return subscriptions.size();
    }
}
