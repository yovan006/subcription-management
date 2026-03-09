/**
 * Validation Module
 * Client-side validation functions
 */

/**
 * Validate email format
 * @param {string} email - Email address
 * @returns {boolean} True if valid
 */
function validateEmail(email) {
    const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return regex.test(email);
}

/**
 * Validate that a field is not empty
 * @param {string} value - Field value
 * @returns {boolean} True if not empty
 */
function validateNotEmpty(value) {
    return value !== null && value !== undefined && value.trim() !== '';
}

/**
 * Validate plan type
 * @param {string} planType - Plan type value
 * @returns {boolean} True if valid
 */
function validatePlanType(planType) {
    const validTypes = ['Basic', 'Standard', 'Premium'];
    return validTypes.includes(planType);
}

/**
 * Validate subscription status
 * @param {string} status - Status value
 * @returns {boolean} True if valid
 */
function validateStatus(status) {
    const validStatuses = ['Active', 'Expired', 'Cancelled'];
    return validStatuses.includes(status);
}

/**
 * Validate subscription form
 * @returns {Object} Validation result with isValid flag and errors array
 */
function validateSubscriptionForm() {
    const errors = [];
    
    // Get form values
    const subscriberName = document.getElementById('subscriberName').value.trim();
    const email = document.getElementById('email').value.trim();
    const planType = document.getElementById('planType').value;
    const startDate = document.getElementById('subscriptionStartDate').value;
    const endDate = document.getElementById('subscriptionEndDate').value;
    const status = document.getElementById('subscriptionStatus').value;
    
    // Validate subscriber name
    if (!validateNotEmpty(subscriberName)) {
        errors.push('Subscriber name is required');
    }
    
    // Validate email
    if (!validateNotEmpty(email)) {
        errors.push('Email is required');
    } else if (!validateEmail(email)) {
        errors.push('Email format is invalid');
    }
    
    // Validate plan type
    if (!validateNotEmpty(planType)) {
        errors.push('Plan type is required');
    } else if (!validatePlanType(planType)) {
        errors.push('Invalid plan type selected');
    }
    
    // Validate dates
    if (!startDate) {
        errors.push('Start date is required');
    }
    
    if (!endDate) {
        errors.push('End date is required');
    }
    
    // Validate status
    if (!validateNotEmpty(status)) {
        errors.push('Status is required');
    } else if (!validateStatus(status)) {
        errors.push('Invalid status selected');
    }
    
    return {
        isValid: errors.length === 0,
        errors: errors
    };
}

/**
 * Add visual validation feedback to a field
 * @param {HTMLElement} field - Form field element
 * @param {boolean} isValid - Whether the field is valid
 */
function setFieldValidation(field, isValid) {
    if (isValid) {
        field.style.borderColor = 'var(--success-color)';
    } else {
        field.style.borderColor = 'var(--danger-color)';
    }
}

/**
 * Clear validation styling from a field
 * @param {HTMLElement} field - Form field element
 */
function clearFieldValidation(field) {
    field.style.borderColor = '';
}

/**
 * Clear all validation styling from the form
 */
function clearFormValidation() {
    const fields = [
        'subscriberName',
        'email',
        'planType',
        'subscriptionStartDate',
        'subscriptionEndDate',
        'subscriptionStatus'
    ];
    
    fields.forEach(fieldId => {
        const field = document.getElementById(fieldId);
        if (field) {
            clearFieldValidation(field);
        }
    });
}
