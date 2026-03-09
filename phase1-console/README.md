# Phase 1: Console Application

## Overview
This is a Core Java console-based Subscription Management System that demonstrates business logic and CRUD operations using in-memory data structures.

## Features
- ✅ Add new subscriptions
- ✅ View all subscriptions
- ✅ Update subscription details
- ✅ Delete subscriptions
- ✅ Search subscriptions by name (case-insensitive)
- ✅ Filter subscriptions by status
- ✅ Input validation for all fields
- ✅ Visual distinction for expired subscriptions

## Technology Stack
- Core Java (JDK 8+)
- Collections Framework (ArrayList, HashMap)
- Scanner for user input
- Object-oriented design principles

## Project Structure
```
phase1-console/
├── src/
│   └── com/
│       └── subscription/
│           ├── Main.java                    # Entry point with menu
│           ├── model/
│           │   └── Subscription.java        # POJO model
│           └── manager/
│               └── SubscriptionManager.java # Business logic
└── README.md
```

## How to Run

### Compile
```bash
cd phase1-console/src
javac com/subscription/Main.java
```

### Run
```bash
java com.subscription.Main
```

## Usage

### Main Menu
The application presents a menu-driven interface with the following options:

1. **Add New Subscription**: Create a new subscription record
2. **View All Subscriptions**: Display all subscription records
3. **Update Subscription**: Modify an existing subscription
4. **Delete Subscription**: Remove a subscription from the system
5. **Search by Subscriber Name**: Find subscriptions by name (partial match)
6. **Filter by Status**: View subscriptions with a specific status
0. **Exit**: Close the application

### Data Fields
- **Subscription ID**: Auto-generated unique identifier
- **Subscriber Name**: Name of the subscriber (required)
- **Email**: Email address (required)
- **Plan Type**: Basic, Standard, or Premium (required)
- **Start Date**: Subscription start date (yyyy-MM-dd format)
- **End Date**: Subscription end date (yyyy-MM-dd format)
- **Status**: Active, Expired, or Cancelled (required)
- **Created Date/Time**: Auto-generated timestamp

### Validation Rules
- Subscriber name, email, and plan type are mandatory
- Plan type must be: Basic, Standard, or Premium
- Status must be: Active, Expired, or Cancelled
- Dates must be in yyyy-MM-dd format

## Example Usage

### Adding a Subscription
```
--- Add New Subscription ---
Subscriber Name: John Doe
Email: john.doe@example.com
Plan Type (1=Basic, 2=Standard, 3=Premium): 
Enter choice: 3
Start Date (yyyy-MM-dd): 2024-01-01
End Date (yyyy-MM-dd): 2024-12-31
Status (1=Active, 2=Expired, 3=Cancelled): 
Enter choice: 1

✅ Subscription created successfully!
Subscription ID: 1
```

### Searching by Name
```
--- Search by Subscriber Name ---
Enter search term: john

Found 1 subscription(s):
========================================================================================================================
ID    Name                 Email                          Plan       Start Date   End Date     Status     Created             
========================================================================================================================
1     John Doe             john.doe@example.com           Premium    2024-01-01   2024-12-31   Active     2024-01-15 10:30:00
========================================================================================================================
```

## Data Storage
- Uses **ArrayList** for ordered storage and iteration
- Uses **HashMap** for O(1) lookup by subscription ID
- Both data structures are synchronized to maintain consistency
- Data is stored in-memory and will be lost when the application exits

## Design Principles
- **Single Responsibility**: Each class has one clear purpose
- **Encapsulation**: Data fields are private with public getters/setters
- **Validation**: All user inputs are validated before processing
- **Error Handling**: Graceful error handling with user-friendly messages
- **User Experience**: Clear menu structure and formatted output

## Limitations
- Data is not persisted (in-memory only)
- No multi-user support
- No authentication or authorization
- Console-based interface only

## Next Steps
Proceed to **Phase 2** for a Spring Boot backend with MySQL database persistence and RESTful APIs.
