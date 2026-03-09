# API Documentation

Complete REST API documentation for the Subscription Management System backend.

## Base URL

```
http://localhost:8080/api/subscriptions
```

## Authentication

Currently, no authentication is required. All endpoints are publicly accessible.

## Common Headers

```
Content-Type: application/json
Accept: application/json
```

## HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request succeeded |
| 201 | Created - Resource created successfully |
| 400 | Bad Request - Validation failed |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Server error |

## Error Response Format

All error responses follow this structure:

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Validation failed",
  "path": "/api/subscriptions",
  "validationErrors": [
    "Subscriber name cannot be empty",
    "Email format is invalid"
  ]
}
```

---

## Endpoints

### 1. Create Subscription

Create a new subscription record.

**Endpoint**: `POST /api/subscriptions`

**Request Body**:
```json
{
  "subscriberName": "John Doe",
  "email": "john.doe@example.com",
  "planType": "Premium",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active"
}
```

**Success Response** (201 Created):
```json
{
  "subscriptionId": 1,
  "subscriberName": "John Doe",
  "email": "john.doe@example.com",
  "planType": "Premium",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active",
  "createdDateTime": "2024-01-15T10:30:00"
}
```

**Validation Rules**:
- `subscriberName`: Required, not empty
- `email`: Required, valid email format
- `planType`: Required, must be "Basic", "Standard", or "Premium"
- `subscriptionStartDate`: Required, valid date
- `subscriptionEndDate`: Required, valid date
- `subscriptionStatus`: Required, must be "Active", "Expired", or "Cancelled"

**Error Response** (400 Bad Request):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Validation failed",
  "path": "/api/subscriptions",
  "validationErrors": [
    "Subscriber name cannot be empty",
    "Email format is invalid",
    "Plan type must be Basic, Standard, or Premium"
  ]
}
```

**cURL Example**:
```bash
curl -X POST http://localhost:8080/api/subscriptions \
  -H "Content-Type: application/json" \
  -d '{
    "subscriberName": "John Doe",
    "email": "john.doe@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active"
  }'
```

---

### 2. Get All Subscriptions

Retrieve all subscription records.

**Endpoint**: `GET /api/subscriptions`

**Request**: No body required

**Success Response** (200 OK):
```json
[
  {
    "subscriptionId": 1,
    "subscriberName": "John Doe",
    "email": "john.doe@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T10:30:00"
  },
  {
    "subscriptionId": 2,
    "subscriberName": "Jane Smith",
    "email": "jane.smith@example.com",
    "planType": "Standard",
    "subscriptionStartDate": "2024-02-01",
    "subscriptionEndDate": "2024-08-01",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T11:00:00"
  }
]
```

**Empty Response** (200 OK):
```json
[]
```

**cURL Example**:
```bash
curl http://localhost:8080/api/subscriptions
```

---

### 3. Get Subscription by ID

Retrieve a specific subscription by its ID.

**Endpoint**: `GET /api/subscriptions/{id}`

**Path Parameters**:
- `id` (required): Subscription ID (Long)

**Success Response** (200 OK):
```json
{
  "subscriptionId": 1,
  "subscriberName": "John Doe",
  "email": "john.doe@example.com",
  "planType": "Premium",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active",
  "createdDateTime": "2024-01-15T10:30:00"
}
```

**Error Response** (404 Not Found):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Subscription not found with ID: 999",
  "path": "/api/subscriptions/999",
  "validationErrors": []
}
```

**cURL Example**:
```bash
curl http://localhost:8080/api/subscriptions/1
```

---

### 4. Update Subscription

Update an existing subscription record.

**Endpoint**: `PUT /api/subscriptions/{id}`

**Path Parameters**:
- `id` (required): Subscription ID (Long)

**Request Body**:
```json
{
  "subscriberName": "John Doe Updated",
  "email": "john.updated@example.com",
  "planType": "Standard",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active"
}
```

**Success Response** (200 OK):
```json
{
  "subscriptionId": 1,
  "subscriberName": "John Doe Updated",
  "email": "john.updated@example.com",
  "planType": "Standard",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active",
  "createdDateTime": "2024-01-15T10:30:00"
}
```

**Error Response** (404 Not Found):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Subscription not found with ID: 999",
  "path": "/api/subscriptions/999",
  "validationErrors": []
}
```

**Error Response** (400 Bad Request):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Validation failed",
  "path": "/api/subscriptions/1",
  "validationErrors": [
    "Email format is invalid"
  ]
}
```

**cURL Example**:
```bash
curl -X PUT http://localhost:8080/api/subscriptions/1 \
  -H "Content-Type: application/json" \
  -d '{
    "subscriberName": "John Doe Updated",
    "email": "john.updated@example.com",
    "planType": "Standard",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active"
  }'
```

---

### 5. Delete Subscription

Delete a subscription record.

**Endpoint**: `DELETE /api/subscriptions/{id}`

**Path Parameters**:
- `id` (required): Subscription ID (Long)

**Success Response** (200 OK):
```
(Empty body)
```

**Error Response** (404 Not Found):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Subscription not found with ID: 999",
  "path": "/api/subscriptions/999",
  "validationErrors": []
}
```

**cURL Example**:
```bash
curl -X DELETE http://localhost:8080/api/subscriptions/1
```

---

### 6. Search Subscriptions by Name

Search for subscriptions by subscriber name (case-insensitive, partial match).

**Endpoint**: `GET /api/subscriptions/search`

**Query Parameters**:
- `name` (required): Search term (String)

**Example**: `GET /api/subscriptions/search?name=john`

**Success Response** (200 OK):
```json
[
  {
    "subscriptionId": 1,
    "subscriberName": "John Doe",
    "email": "john.doe@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T10:30:00"
  },
  {
    "subscriptionId": 3,
    "subscriberName": "Johnny Walker",
    "email": "johnny@example.com",
    "planType": "Basic",
    "subscriptionStartDate": "2024-03-01",
    "subscriptionEndDate": "2024-09-01",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T12:00:00"
  }
]
```

**Empty Response** (200 OK):
```json
[]
```

**Notes**:
- Search is case-insensitive
- Partial matches are returned
- Empty search term returns empty array

**cURL Example**:
```bash
curl "http://localhost:8080/api/subscriptions/search?name=john"
```

---

### 7. Filter Subscriptions by Status

Filter subscriptions by their status.

**Endpoint**: `GET /api/subscriptions/filter`

**Query Parameters**:
- `status` (required): Subscription status (String)
  - Valid values: "Active", "Expired", "Cancelled"

**Example**: `GET /api/subscriptions/filter?status=Active`

**Success Response** (200 OK):
```json
[
  {
    "subscriptionId": 1,
    "subscriberName": "John Doe",
    "email": "john.doe@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T10:30:00"
  },
  {
    "subscriptionId": 2,
    "subscriberName": "Jane Smith",
    "email": "jane.smith@example.com",
    "planType": "Standard",
    "subscriptionStartDate": "2024-02-01",
    "subscriptionEndDate": "2024-08-01",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T11:00:00"
  }
]
```

**Empty Response** (200 OK):
```json
[]
```

**Notes**:
- Status must match exactly (case-sensitive)
- Valid statuses: "Active", "Expired", "Cancelled"
- Empty status returns empty array

**cURL Examples**:
```bash
# Filter by Active
curl "http://localhost:8080/api/subscriptions/filter?status=Active"

# Filter by Expired
curl "http://localhost:8080/api/subscriptions/filter?status=Expired"

# Filter by Cancelled
curl "http://localhost:8080/api/subscriptions/filter?status=Cancelled"
```

---

## Data Types

### Subscription Object

```typescript
{
  subscriptionId: Long,           // Auto-generated, read-only
  subscriberName: String,         // Required, max 255 chars
  email: String,                  // Required, valid email, max 255 chars
  planType: String,               // Required, enum: "Basic" | "Standard" | "Premium"
  subscriptionStartDate: Date,    // Required, format: "YYYY-MM-DD"
  subscriptionEndDate: Date,      // Required, format: "YYYY-MM-DD"
  subscriptionStatus: String,     // Required, enum: "Active" | "Expired" | "Cancelled"
  createdDateTime: DateTime       // Auto-generated, read-only, format: "YYYY-MM-DDTHH:mm:ss"
}
```

### Error Response Object

```typescript
{
  timestamp: DateTime,            // ISO 8601 format
  status: Integer,                // HTTP status code
  error: String,                  // Error type
  message: String,                // Error message
  path: String,                   // Request path
  validationErrors: String[]      // Array of validation error messages
}
```

---

## Validation Rules

### Subscriber Name
- **Required**: Yes
- **Type**: String
- **Max Length**: 255 characters
- **Validation**: Cannot be null, empty, or whitespace only

### Email
- **Required**: Yes
- **Type**: String
- **Max Length**: 255 characters
- **Format**: Must match email pattern `^[^\s@]+@[^\s@]+\.[^\s@]+$`
- **Validation**: Cannot be null, empty, or whitespace only

### Plan Type
- **Required**: Yes
- **Type**: String (Enum)
- **Valid Values**: "Basic", "Standard", "Premium"
- **Case Sensitive**: Yes
- **Validation**: Must be one of the valid values

### Subscription Start Date
- **Required**: Yes
- **Type**: Date
- **Format**: "YYYY-MM-DD"
- **Validation**: Cannot be null

### Subscription End Date
- **Required**: Yes
- **Type**: Date
- **Format**: "YYYY-MM-DD"
- **Validation**: Cannot be null

### Subscription Status
- **Required**: Yes
- **Type**: String (Enum)
- **Valid Values**: "Active", "Expired", "Cancelled"
- **Case Sensitive**: Yes
- **Validation**: Must be one of the valid values

### Subscription ID
- **Auto-generated**: Yes
- **Type**: Long
- **Editable**: No
- **Note**: Automatically generated by the database

### Created Date Time
- **Auto-generated**: Yes
- **Type**: DateTime
- **Editable**: No
- **Note**: Automatically set to current timestamp on creation

---

## Testing with Postman

### Import Collection

Create a Postman collection with these requests:

1. **Create Subscription**
   - Method: POST
   - URL: `{{baseUrl}}/api/subscriptions`
   - Body: Raw JSON (see Create Subscription example)

2. **Get All Subscriptions**
   - Method: GET
   - URL: `{{baseUrl}}/api/subscriptions`

3. **Get Subscription by ID**
   - Method: GET
   - URL: `{{baseUrl}}/api/subscriptions/{{subscriptionId}}`

4. **Update Subscription**
   - Method: PUT
   - URL: `{{baseUrl}}/api/subscriptions/{{subscriptionId}}`
   - Body: Raw JSON (see Update Subscription example)

5. **Delete Subscription**
   - Method: DELETE
   - URL: `{{baseUrl}}/api/subscriptions/{{subscriptionId}}`

6. **Search by Name**
   - Method: GET
   - URL: `{{baseUrl}}/api/subscriptions/search?name={{searchTerm}}`

7. **Filter by Status**
   - Method: GET
   - URL: `{{baseUrl}}/api/subscriptions/filter?status={{status}}`

### Environment Variables

```json
{
  "baseUrl": "http://localhost:8080",
  "subscriptionId": "1",
  "searchTerm": "john",
  "status": "Active"
}
```

---

## Rate Limiting

Currently, no rate limiting is implemented. All endpoints can be called without restrictions.

## CORS

CORS is enabled for all origins (`*`). In production, configure specific allowed origins.

## Versioning

Current API version: v1 (implicit in base URL)

Future versions may use: `/api/v2/subscriptions`

---

## Support

For issues or questions about the API:
1. Check this documentation
2. Review the backend README
3. Check server logs for detailed error information
4. Verify the backend is running on the correct port

---

**Last Updated**: 2024-01-15
**API Version**: 1.0.0
