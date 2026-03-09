package com.subscription.service;

import com.subscription.exception.ResourceNotFoundException;
import com.subscription.exception.ValidationException;
import com.subscription.model.Subscription;
import com.subscription.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
@Transactional
public class SubscriptionService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static final List<String> VALID_PLAN_TYPES = List.of("Basic", "Standard", "Premium");
    private static final List<String> VALID_STATUSES = List.of("Active", "Expired", "Cancelled");

    @Autowired
    private SubscriptionRepository repository;

    /**
     * Create a new subscription
     * @param subscription The subscription to create
     * @return The created subscription with generated ID
     * @throws ValidationException if validation fails
     */
    public Subscription createSubscription(Subscription subscription) {
        validateSubscription(subscription);
        return repository.save(subscription);
    }

    /**
     * Get all subscriptions
     * @return List of all subscriptions
     */
    @Transactional(readOnly = true)
    public List<Subscription> getAllSubscriptions() {
        return repository.findAll();
    }

    /**
     * Get a subscription by ID
     * @param id The subscription ID
     * @return The subscription
     * @throws ResourceNotFoundException if subscription not found
     */
    @Transactional(readOnly = true)
    public Subscription getSubscriptionById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subscription not found with ID: " + id));
    }

    /**
     * Update an existing subscription
     * @param id The subscription ID
     * @param subscriptionDetails The updated subscription details
     * @return The updated subscription
     * @throws ResourceNotFoundException if subscription not found
     * @throws ValidationException if validation fails
     */
    public Subscription updateSubscription(Long id, Subscription subscriptionDetails) {
        Subscription subscription = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subscription not found with ID: " + id));

        validateSubscription(subscriptionDetails);

        subscription.setSubscriberName(subscriptionDetails.getSubscriberName());
        subscription.setEmail(subscriptionDetails.getEmail());
        subscription.setPlanType(subscriptionDetails.getPlanType());
        subscription.setSubscriptionStartDate(subscriptionDetails.getSubscriptionStartDate());
        subscription.setSubscriptionEndDate(subscriptionDetails.getSubscriptionEndDate());
        subscription.setSubscriptionStatus(subscriptionDetails.getSubscriptionStatus());

        return repository.save(subscription);
    }

    /**
     * Delete a subscription
     * @param id The subscription ID
     * @throws ResourceNotFoundException if subscription not found
     */
    public void deleteSubscription(Long id) {
        Subscription subscription = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subscription not found with ID: " + id));
        
        repository.delete(subscription);
    }

    /**
     * Search subscriptions by name
     * @param name The search term
     * @return List of matching subscriptions
     */
    @Transactional(readOnly = true)
    public List<Subscription> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return repository.findBySubscriberNameContainingIgnoreCase(name.trim());
    }

    /**
     * Filter subscriptions by status
     * @param status The subscription status
     * @return List of subscriptions with matching status
     */
    @Transactional(readOnly = true)
    public List<Subscription> filterByStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return repository.findBySubscriptionStatus(status);
    }

    /**
     * Validate subscription data
     * @param subscription The subscription to validate
     * @throws ValidationException if validation fails
     */
    private void validateSubscription(Subscription subscription) {
        List<String> errors = new ArrayList<>();

        // Validate mandatory fields
        validateMandatoryFields(subscription, errors);

        // Validate email format
        validateEmail(subscription.getEmail(), errors);

        // Validate plan type
        validatePlanType(subscription.getPlanType(), errors);

        // Validate status
        validateStatus(subscription.getSubscriptionStatus(), errors);

        if (!errors.isEmpty()) {
            throw new ValidationException("Validation failed", errors);
        }
    }

    /**
     * Validate mandatory fields
     */
    private void validateMandatoryFields(Subscription subscription, List<String> errors) {
        if (subscription.getSubscriberName() == null || 
            subscription.getSubscriberName().trim().isEmpty()) {
            errors.add("Subscriber name cannot be empty");
        }

        if (subscription.getEmail() == null || 
            subscription.getEmail().trim().isEmpty()) {
            errors.add("Email cannot be empty");
        }

        if (subscription.getPlanType() == null || 
            subscription.getPlanType().trim().isEmpty()) {
            errors.add("Plan type cannot be empty");
        }

        if (subscription.getSubscriptionStartDate() == null) {
            errors.add("Start date cannot be null");
        }

        if (subscription.getSubscriptionEndDate() == null) {
            errors.add("End date cannot be null");
        }

        if (subscription.getSubscriptionStatus() == null || 
            subscription.getSubscriptionStatus().trim().isEmpty()) {
            errors.add("Status cannot be empty");
        }
    }

    /**
     * Validate email format
     */
    private void validateEmail(String email, List<String> errors) {
        if (email != null && !email.trim().isEmpty()) {
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                errors.add("Email format is invalid");
            }
        }
    }

    /**
     * Validate plan type
     */
    private void validatePlanType(String planType, List<String> errors) {
        if (planType != null && !planType.trim().isEmpty()) {
            if (!VALID_PLAN_TYPES.contains(planType)) {
                errors.add("Plan type must be Basic, Standard, or Premium");
            }
        }
    }

    /**
     * Validate status
     */
    private void validateStatus(String status, List<String> errors) {
        if (status != null && !status.trim().isEmpty()) {
            if (!VALID_STATUSES.contains(status)) {
                errors.add("Status must be Active, Expired, or Cancelled");
            }
        }
    }
}
