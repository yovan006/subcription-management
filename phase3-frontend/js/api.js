/**
 * API Communication Module
 * Handles all HTTP requests to the backend API
 */

const API_BASE_URL = 'http://localhost:8080/api/subscriptions';

/**
 * Handle API response
 * @param {Response} response - Fetch API response
 * @returns {Promise} Parsed JSON or error
 */
async function handleResponse(response) {
    const contentType = response.headers.get('content-type');
    
    if (!response.ok) {
        if (contentType && contentType.includes('application/json')) {
            const error = await response.json();
            throw {
                status: response.status,
                message: error.message || 'An error occurred',
                validationErrors: error.validationErrors || []
            };
        } else {
            throw {
                status: response.status,
                message: `HTTP Error: ${response.status} ${response.statusText}`,
                validationErrors: []
            };
        }
    }
    
    // Handle empty responses (like DELETE)
    if (response.status === 204 || !contentType) {
        return null;
    }
    
    if (contentType && contentType.includes('application/json')) {
        return await response.json();
    }
    
    return null;
}

/**
 * Create a new subscription
 * @param {Object} data - Subscription data
 * @returns {Promise<Object>} Created subscription
 */
async function createSubscription(data) {
    const response = await fetch(API_BASE_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(data)
    });
    return handleResponse(response);
}

/**
 * Get all subscriptions
 * @returns {Promise<Array>} List of subscriptions
 */
async function getAllSubscriptions() {
    const response = await fetch(API_BASE_URL);
    return handleResponse(response);
}

/**
 * Get a subscription by ID
 * @param {number} id - Subscription ID
 * @returns {Promise<Object>} Subscription object
 */
async function getSubscriptionById(id) {
    const response = await fetch(`${API_BASE_URL}/${id}`);
    return handleResponse(response);
}

/**
 * Update a subscription
 * @param {number} id - Subscription ID
 * @param {Object} data - Updated subscription data
 * @returns {Promise<Object>} Updated subscription
 */
async function updateSubscription(id, data) {
    const response = await fetch(`${API_BASE_URL}/${id}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(data)
    });
    return handleResponse(response);
}

/**
 * Delete a subscription
 * @param {number} id - Subscription ID
 * @returns {Promise<void>}
 */
async function deleteSubscription(id) {
    const response = await fetch(`${API_BASE_URL}/${id}`, {
        method: 'DELETE'
    });
    return handleResponse(response);
}

/**
 * Search subscriptions by name
 * @param {string} name - Search term
 * @returns {Promise<Array>} List of matching subscriptions
 */
async function searchByName(name) {
    const response = await fetch(`${API_BASE_URL}/search?name=${encodeURIComponent(name)}`);
    return handleResponse(response);
}

/**
 * Filter subscriptions by status
 * @param {string} status - Subscription status
 * @returns {Promise<Array>} List of filtered subscriptions
 */
async function filterByStatus(status) {
    const response = await fetch(`${API_BASE_URL}/filter?status=${encodeURIComponent(status)}`);
    return handleResponse(response);
}
