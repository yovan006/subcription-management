package com.subscription.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Subscription {
    private Long subscriptionId;
    private String subscriberName;
    private String email;
    private String planType;
    private LocalDate subscriptionStartDate;
    private LocalDate subscriptionEndDate;
    private String subscriptionStatus;
    private LocalDateTime createdDateTime;

    // Constructor with all fields except ID and createdDateTime (auto-generated)
    public Subscription(String subscriberName, String email, String planType,
                       LocalDate subscriptionStartDate, LocalDate subscriptionEndDate,
                       String subscriptionStatus) {
        this.subscriberName = subscriberName;
        this.email = email;
        this.planType = planType;
        this.subscriptionStartDate = subscriptionStartDate;
        this.subscriptionEndDate = subscriptionEndDate;
        this.subscriptionStatus = subscriptionStatus;
    }

    // Full constructor (used internally)
    public Subscription(Long subscriptionId, String subscriberName, String email,
                       String planType, LocalDate subscriptionStartDate,
                       LocalDate subscriptionEndDate, String subscriptionStatus,
                       LocalDateTime createdDateTime) {
        this.subscriptionId = subscriptionId;
        this.subscriberName = subscriberName;
        this.email = email;
        this.planType = planType;
        this.subscriptionStartDate = subscriptionStartDate;
        this.subscriptionEndDate = subscriptionEndDate;
        this.subscriptionStatus = subscriptionStatus;
        this.createdDateTime = createdDateTime;
    }

    // Getters and Setters
    public Long getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(Long subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String getSubscriberName() {
        return subscriberName;
    }

    public void setSubscriberName(String subscriberName) {
        this.subscriberName = subscriberName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public LocalDate getSubscriptionStartDate() {
        return subscriptionStartDate;
    }

    public void setSubscriptionStartDate(LocalDate subscriptionStartDate) {
        this.subscriptionStartDate = subscriptionStartDate;
    }

    public LocalDate getSubscriptionEndDate() {
        return subscriptionEndDate;
    }

    public void setSubscriptionEndDate(LocalDate subscriptionEndDate) {
        this.subscriptionEndDate = subscriptionEndDate;
    }

    public String getSubscriptionStatus() {
        return subscriptionStatus;
    }

    public void setSubscriptionStatus(String subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return "Subscription Details:\n" +
               "  ID: " + subscriptionId + "\n" +
               "  Subscriber Name: " + subscriberName + "\n" +
               "  Email: " + email + "\n" +
               "  Plan Type: " + planType + "\n" +
               "  Start Date: " + subscriptionStartDate.format(dateFormatter) + "\n" +
               "  End Date: " + subscriptionEndDate.format(dateFormatter) + "\n" +
               "  Status: " + subscriptionStatus + "\n" +
               "  Created: " + createdDateTime.format(dateTimeFormatter);
    }
}
