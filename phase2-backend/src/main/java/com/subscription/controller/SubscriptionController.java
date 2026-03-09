package com.subscription.controller;

import com.subscription.model.Subscription;
import com.subscription.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin(origins = "*")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    /**
     * Create a new subscription
     * POST /api/subscriptions
     */
    @PostMapping
    public ResponseEntity<Subscription> createSubscription(@RequestBody Subscription subscription) {
        Subscription created = subscriptionService.createSubscription(subscription);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    /**
     * Get all subscriptions
     * GET /api/subscriptions
     */
    @GetMapping
    public ResponseEntity<List<Subscription>> getAllSubscriptions() {
        List<Subscription> subscriptions = subscriptionService.getAllSubscriptions();
        return new ResponseEntity<>(subscriptions, HttpStatus.OK);
    }

    /**
     * Get a subscription by ID
     * GET /api/subscriptions/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Subscription> getSubscriptionById(@PathVariable Long id) {
        Subscription subscription = subscriptionService.getSubscriptionById(id);
        return new ResponseEntity<>(subscription, HttpStatus.OK);
    }

    /**
     * Update a subscription
     * PUT /api/subscriptions/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Subscription> updateSubscription(
            @PathVariable Long id,
            @RequestBody Subscription subscriptionDetails) {
        Subscription updated = subscriptionService.updateSubscription(id, subscriptionDetails);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    /**
     * Delete a subscription
     * DELETE /api/subscriptions/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubscription(@PathVariable Long id) {
        subscriptionService.deleteSubscription(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    /**
     * Search subscriptions by name
     * GET /api/subscriptions/search?name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Subscription>> searchByName(@RequestParam String name) {
        List<Subscription> subscriptions = subscriptionService.searchByName(name);
        return new ResponseEntity<>(subscriptions, HttpStatus.OK);
    }

    /**
     * Filter subscriptions by status
     * GET /api/subscriptions/filter?status={status}
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Subscription>> filterByStatus(@RequestParam String status) {
        List<Subscription> subscriptions = subscriptionService.filterByStatus(status);
        return new ResponseEntity<>(subscriptions, HttpStatus.OK);
    }
}
