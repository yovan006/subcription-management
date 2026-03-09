package com.subscription.repository;

import com.subscription.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    /**
     * Find subscriptions by subscriber name containing the search term (case-insensitive)
     * @param name The search term
     * @return List of matching subscriptions
     */
    List<Subscription> findBySubscriberNameContainingIgnoreCase(String name);

    /**
     * Find subscriptions by status
     * @param status The subscription status
     * @return List of subscriptions with matching status
     */
    List<Subscription> findBySubscriptionStatus(String status);
}
