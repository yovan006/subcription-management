/**
 * UI Module
 * Handles DOM manipulation and UI updates
 */

/**
 * Show loading spinner
 */
function showLoading() {
    document.getElementById('loadingSpinner').style.display = 'block';
    document.getElementById('emptyState').style.display = 'none';
    document.getElementById('subscriptionTable').style.display = 'none';
}

/**
 * Hide loading spinner
 */
function hideLoading() {
    document.getElementById('loadingSpinner').style.display = 'none';
}

/**
 * Show empty state
 */
function showEmptyState() {
    document.getElementById('emptyState').style.display = 'block';
    document.getElementById('subscriptionTable').style.display = 'none';
}

/**
 * Hide empty state
 */
function hideEmptyState() {
    document.getElementById('emptyState').style.display = 'none';
    document.getElementById('subscriptionTable').style.display = 'table';
}

/**
 * Update subscription count badge
 * @param {number} count - Number of subscriptions
 */
function updateSubscriptionCount(count) {
    document.getElementById('subscriptionCount').textContent = count;
}

/**
 * Format date for display
 * @param {string} dateString - ISO date string
 * @returns {string} Formatted date
 */
function formatDate(dateString) {
    if (!dateString) return '';
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { 
        year: 'numeric', 
        month: 'short', 
        day: 'numeric' 
    });
}

/**
 * Format datetime for display
 * @param {string} dateTimeString - ISO datetime string
 * @returns {string} Formatted datetime
 */
function formatDateTime(dateTimeString) {
    if (!dateTimeString) return '';
    const date = new Date(dateTimeString);
    return date.toLocaleString('en-US', { 
        year: 'numeric', 
        month: 'short', 
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

/**
 * Get status badge HTML
 * @param {string} status - Subscription status
 * @returns {string} HTML for status badge
 */
function getStatusBadge(status) {
    const statusClass = `status-${status.toLowerCase()}`;
    return `<span class="status-badge ${statusClass}">${status}</span>`;
}

/**
 * Get plan badge HTML
 * @param {string} planType - Plan type
 * @returns {string} HTML for plan badge
 */
function getPlanBadge(planType) {
    const planClass = `plan-${planType.toLowerCase()}`;
    return `<span class="plan-badge ${planClass}">${planType}</span>`;
}

/**
 * Create a subscription row element
 * @param {Object} subscription - Subscription object
 * @returns {HTMLElement} Table row element
 */
function createSubscriptionRow(subscription) {
    const row = document.createElement('tr');
    
    // Add expired class if status is Expired
    if (subscription.subscriptionStatus === 'Expired') {
        row.classList.add('subscription-expired');
    }
    
    row.innerHTML = `
        <td>${subscription.subscriptionId}</td>
        <td><strong>${escapeHtml(subscription.subscriberName)}</strong></td>
        <td>${escapeHtml(subscription.email)}</td>
        <td>${getPlanBadge(subscription.planType)}</td>
        <td>${formatDate(subscription.subscriptionStartDate)}</td>
        <td>${formatDate(subscription.subscriptionEndDate)}</td>
        <td>${getStatusBadge(subscription.subscriptionStatus)}</td>
        <td>${formatDateTime(subscription.createdDateTime)}</td>
        <td>
            <div class="action-buttons">
                <button class="btn btn-edit" onclick="editSubscription(${subscription.subscriptionId})">
                    <span class="btn-icon">✏️</span>
                    <span class="btn-text">Edit</span>
                </button>
                <button class="btn btn-delete" onclick="confirmDelete(${subscription.subscriptionId})">
                    <span class="btn-icon">🗑️</span>
                    <span class="btn-text">Delete</span>
                </button>
            </div>
        </td>
    `;
    
    return row;
}

/**
 * Render subscriptions in the table
 * @param {Array} subscriptions - Array of subscription objects
 */
function renderSubscriptions(subscriptions) {
    const tbody = document.getElementById('subscriptionList');
    tbody.innerHTML = '';
    
    if (!subscriptions || subscriptions.length === 0) {
        showEmptyState();
        updateSubscriptionCount(0);
        return;
    }
    
    hideEmptyState();
    updateSubscriptionCount(subscriptions.length);
    
    subscriptions.forEach((subscription, index) => {
        const row = createSubscriptionRow(subscription);
        // Add staggered animation delay
        row.style.animationDelay = `${index * 0.05}s`;
        tbody.appendChild(row);
    });
}

/**
 * Show alert message
 * @param {string} message - Alert message
 * @param {string} type - Alert type ('success' or 'error')
 */
function showAlert(message, type = 'success') {
    const alertContainer = document.getElementById('alertContainer');
    
    const alert = document.createElement('div');
    alert.className = `alert alert-${type}`;
    
    const icon = type === 'success' ? '✅' : '❌';
    const title = type === 'success' ? 'Success' : 'Error';
    
    alert.innerHTML = `
        <span class="alert-icon">${icon}</span>
        <div class="alert-content">
            <div class="alert-title">${title}</div>
            <div class="alert-message">${escapeHtml(message)}</div>
        </div>
    `;
    
    alertContainer.appendChild(alert);
    
    // Auto-remove after 5 seconds
    setTimeout(() => {
        alert.style.animation = 'slideOutRight 0.3s ease-out';
        setTimeout(() => {
            alertContainer.removeChild(alert);
        }, 300);
    }, 5000);
}

/**
 * Show success message
 * @param {string} message - Success message
 */
function showSuccess(message) {
    showAlert(message, 'success');
}

/**
 * Show error message
 * @param {string} message - Error message
 */
function showError(message) {
    showAlert(message, 'error');
}

/**
 * Populate form with subscription data for editing
 * @param {Object} subscription - Subscription object
 */
function populateForm(subscription) {
    document.getElementById('subscriptionId').value = subscription.subscriptionId;
    document.getElementById('subscriberName').value = subscription.subscriberName;
    document.getElementById('email').value = subscription.email;
    document.getElementById('planType').value = subscription.planType;
    document.getElementById('subscriptionStartDate').value = subscription.subscriptionStartDate;
    document.getElementById('subscriptionEndDate').value = subscription.subscriptionEndDate;
    document.getElementById('subscriptionStatus').value = subscription.subscriptionStatus;
    
    // Update form title and buttons
    document.getElementById('formTitle').innerHTML = `
        <span class="icon">✏️</span>
        Edit Subscription #${subscription.subscriptionId}
    `;
    document.getElementById('submitBtn').innerHTML = `
        <span class="btn-icon">💾</span>
        <span class="btn-text">Update Subscription</span>
    `;
    document.getElementById('cancelBtn').style.display = 'inline-flex';
    
    // Scroll to form
    document.querySelector('.form-card').scrollIntoView({ behavior: 'smooth', block: 'start' });
}

/**
 * Reset form to initial state
 */
function resetForm() {
    document.getElementById('subscriptionForm').reset();
    document.getElementById('subscriptionId').value = '';
    
    // Reset form title and buttons
    document.getElementById('formTitle').innerHTML = `
        <span class="icon">➕</span>
        Add New Subscription
    `;
    document.getElementById('submitBtn').innerHTML = `
        <span class="btn-icon">💾</span>
        <span class="btn-text">Save Subscription</span>
    `;
    document.getElementById('cancelBtn').style.display = 'none';
    
    // Clear validation styling
    clearFormValidation();
}

/**
 * Get form data as object
 * @returns {Object} Form data
 */
function getFormData() {
    return {
        subscriberName: document.getElementById('subscriberName').value.trim(),
        email: document.getElementById('email').value.trim(),
        planType: document.getElementById('planType').value,
        subscriptionStartDate: document.getElementById('subscriptionStartDate').value,
        subscriptionEndDate: document.getElementById('subscriptionEndDate').value,
        subscriptionStatus: document.getElementById('subscriptionStatus').value
    };
}

/**
 * Escape HTML to prevent XSS
 * @param {string} text - Text to escape
 * @returns {string} Escaped text
 */
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

/**
 * Add CSS animation for slide out
 */
const style = document.createElement('style');
style.textContent = `
    @keyframes slideOutRight {
        from {
            transform: translateX(0);
            opacity: 1;
        }
        to {
            transform: translateX(400px);
            opacity: 0;
        }
    }
`;
document.head.appendChild(style);
