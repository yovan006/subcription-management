package com.subscription.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subscription_id")
    private Long subscriptionId;

    @Column(name = "subscriber_name", nullable = false, length = 255)
    private String subscriberName;

    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Column(name = "plan_type", nullable = false, length = 50)
    private String planType;

    @Column(name = "subscription_start_date", nullable = false)
    private LocalDate subscriptionStartDate;

    @Column(name = "subscription_end_date", nullable = false)
    private LocalDate subscriptionEndDate;

    @Column(name = "subscription_status", nullable = false, length = 50)
    private String subscriptionStatus;

    @Column(name = "created_date_time", nullable = false, updatable = false)
    private LocalDateTime createdDateTime;

    // Default constructor (required by JPA)
    public Subscription() {
    }

    // Constructor without ID and createdDateTime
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

    // Full constructor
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

    @PrePersist
    protected void onCreate() {
        this.createdDateTime = LocalDateTime.now();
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
        return "Subscription{" +
                "subscriptionId=" + subscriptionId +
                ", subscriberName='" + subscriberName + '\'' +
                ", email='" + email + '\'' +
                ", planType='" + planType + '\'' +
                ", subscriptionStartDate=" + subscriptionStartDate +
                ", subscriptionEndDate=" + subscriptionEndDate +
                ", subscriptionStatus='" + subscriptionStatus + '\'' +
                ", createdDateTime=" + createdDateTime +
                '}';
    }
}
