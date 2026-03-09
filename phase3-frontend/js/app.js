/**
 * Main Application Module
 * Handles application initialization and event handlers
 */

// Application state
let currentSubscriptions = [];
let isEditMode = false;

/**
 * Initialize the application
 */
async function initApp() {
    console.log('Initializing Subscription Management System...');
    
    // Set up event listeners
    setupEventListeners();
    
    // Load initial data
    await loadSubscriptions();
    
    console.log('Application initialized successfully');
}

/**
 * Set up all event listeners
 */
function setupEventListeners() {
    // Form submission
    document.getElementById('subscriptionForm').addEventListener('submit', handleFormSubmit);
    
    // Cancel button
    document.getElementById('cancelBtn').addEventListener('click', handleCancel);
    
    // Search input
    document.getElementById('searchName').addEventListener('input', handleSearch);
    
    // Filter select
    document.getElementById('filterStatus').addEventListener('change', handleFilter);
    
    // Refresh button
    document.getElementById('refreshBtn').addEventListener('click', handleRefresh);
}

/**
 * Load all subscriptions
 */
async function loadSubscriptions() {
    try {
        showLoading();
        currentSubscriptions = await getAllSubscriptions();
        renderSubscriptions(currentSubscriptions);
        hideLoading();
    } catch (error) {
        hideLoading();
        showError('Failed to load subscriptions: ' + error.message);
        console.error('Error loading subscriptions:', error);
    }
}

/**
 * Handle form submission (create or update)
 */
async function handleFormSubmit(event) {
    event.preventDefault();
    
    // Validate form
    const validation = validateSubscriptionForm();
    if (!validation.isValid) {
        showError(validation.errors.join(', '));
        return;
    }
    
    const formData = getFormData();
    const subscriptionId = document.getElementById('subscriptionId').value;
    
    try {
        if (subscriptionId) {
            // Update existing subscription
            await updateSubscription(subscriptionId, formData);
            showSuccess('Subscription updated successfully!');
        } else {
            // Create new subscription
            await createSubscription(formData);
            showSuccess('Subscription created successfully!');
        }
        
        // Reset form and reload data
        resetForm();
        await loadSubscriptions();
        
    } catch (error) {
        handleApiError(error);
    }
}

/**
 * Handle cancel button click
 */
function handleCancel() {
    resetForm();
}

/**
 * Handle search input
 */
async function handleSearch(event) {
    const searchTerm = event.target.value.trim();
    
    // Clear filter when searching
    document.getElementById('filterStatus').value = '';
    
    if (searchTerm === '') {
        // If search is empty, show all subscriptions
        renderSubscriptions(currentSubscriptions);
        return;
    }
    
    try {
        const results = await searchByName(searchTerm);
        renderSubscriptions(results);
    } catch (error) {
        showError('Search failed: ' + error.message);
        console.error('Search error:', error);
    }
}

/**
 * Handle filter change
 */
async function handleFilter(event) {
    const status = event.target.value;
    
    // Clear search when filtering
    document.getElementById('searchName').value = '';
    
    if (status === '') {
        // If no filter, show all subscriptions
        renderSubscriptions(currentSubscriptions);
        return;
    }
    
    try {
        const results = await filterByStatus(status);
        renderSubscriptions(results);
    } catch (error) {
        showError('Filter failed: ' + error.message);
        console.error('Filter error:', error);
    }
}

/**
 * Handle refresh button click
 */
async function handleRefresh() {
    // Clear search and filter
    document.getElementById('searchName').value = '';
    document.getElementById('filterStatus').value = '';
    
    // Reload all subscriptions
    await loadSubscriptions();
    showSuccess('Subscriptions refreshed!');
}

/**
 * Edit a subscription
 * @param {number} id - Subscription ID
 */
async function editSubscription(id) {
    try {
        const subscription = await getSubscriptionById(id);
        populateForm(subscription);
        isEditMode = true;
    } catch (error) {
        showError('Failed to load subscription: ' + error.message);
        console.error('Error loading subscription:', error);
    }
}

/**
 * Confirm and delete a subscription
 * @param {number} id - Subscription ID
 */
function confirmDelete(id) {
    if (confirm('Are you sure you want to delete this subscription? This action cannot be undone.')) {
        deleteSubscriptionById(id);
    }
}

/**
 * Delete a subscription by ID
 * @param {number} id - Subscription ID
 */
async function deleteSubscriptionById(id) {
    try {
        await deleteSubscription(id);
        showSuccess('Subscription deleted successfully!');
        
        // If we were editing this subscription, reset the form
        const currentId = document.getElementById('subscriptionId').value;
        if (currentId == id) {
            resetForm();
        }
        
        // Reload subscriptions
        await loadSubscriptions();
        
    } catch (error) {
        handleApiError(error);
    }
}

/**
 * Handle API errors
 * @param {Object} error - Error object
 */
function handleApiError(error) {
    console.error('API Error:', error);
    
    if (error.status === 400) {
        // Validation error
        if (error.validationErrors && error.validationErrors.length > 0) {
            showError('Validation failed: ' + error.validationErrors.join(', '));
        } else {
            showError('Validation failed: ' + error.message);
        }
    } else if (error.status === 404) {
        // Not found
        showError('Subscription not found');
    } else if (error.status === 500) {
        // Server error
        showError('Server error occurred. Please try again later.');
    } else if (error.message) {
        // Other errors
        showError('Error: ' + error.message);
    } else {
        // Unknown error
        showError('An unexpected error occurred. Please check if the backend server is running.');
    }
}

/**
 * Check if backend is available
 */
async function checkBackendConnection() {
    try {
        await getAllSubscriptions();
        return true;
    } catch (error) {
        console.error('Backend connection failed:', error);
        showError('Cannot connect to backend server. Please ensure the backend is running on http://localhost:8080');
        return false;
    }
}

// Initialize app when DOM is ready
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', initApp);
} else {
    initApp();
}

// Make functions globally available for inline event handlers
window.editSubscription = editSubscription;
window.confirmDelete = confirmDelete;
