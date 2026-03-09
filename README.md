# Subscription Management System

A complete full-stack application for managing subscription records, built in three progressive phases from a console application to a modern web application.

## 🎯 New Here? Start Here!

**👉 [START_HERE.md](START_HERE.md)** - Your complete getting started guide

**Quick Links:**
- 🪟 **Windows User?** → [WINDOWS_SETUP.md](WINDOWS_SETUP.md) (Maven, MySQL, PATH fixes)
- ⚡ **Want it running fast?** → [QUICK_START.md](QUICK_START.md) (5 minutes)
- 📚 **Need API docs?** → [API_DOCUMENTATION.md](API_DOCUMENTATION.md)
- 🐛 **Backend issues?** → [phase2-backend/TROUBLESHOOTING.md](phase2-backend/TROUBLESHOOTING.md)

## 🎯 Project Overview

This project demonstrates the evolution of a subscription management system through three distinct phases:

1. **Phase 1**: Core Java console application with in-memory storage
2. **Phase 2**: Spring Boot RESTful backend with MySQL database
3. **Phase 3**: Modern, animated web frontend with responsive design

## ✨ Features

### Core Functionality
- ✅ Create, Read, Update, Delete (CRUD) subscriptions
- ✅ Search subscriptions by subscriber name
- ✅ Filter subscriptions by status
- ✅ Comprehensive validation (client and server-side)
- ✅ Visual distinction for expired subscriptions
- ✅ Auto-generated IDs and timestamps

### Technical Features
- ✅ RESTful API architecture
- ✅ MySQL database persistence
- ✅ MVC design pattern
- ✅ Global exception handling
- ✅ Responsive web design
- ✅ Smooth animations and transitions
- ✅ Real-time search and filtering
- ✅ Modern, professional UI

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Phase 3: Frontend                        │
│  HTML5 + CSS3 + JavaScript (Vanilla)                        │
│  • Modern UI with animations                                 │
│  • Responsive design                                         │
│  • Client-side validation                                    │
└────────────────────┬────────────────────────────────────────┘
                     │ HTTP/JSON (REST API)
┌────────────────────▼────────────────────────────────────────┐
│                   Phase 2: Backend                           │
│  Spring Boot + Spring Data JPA                              │
│  • REST Controllers                                          │
│  • Service Layer (Business Logic)                           │
│  • Repository Layer (Data Access)                           │
│  • Exception Handling                                        │
└────────────────────┬────────────────────────────────────────┘
                     │ JDBC
┌────────────────────▼────────────────────────────────────────┐
│                  MySQL Database                              │
│  • Persistent storage                                        │
│  • Subscriptions table                                       │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                  Phase 1: Console App                        │
│  Core Java + Collections (ArrayList, HashMap)               │
│  • In-memory storage                                         │
│  • Command-line interface                                    │
│  • Business logic demonstration                              │
└─────────────────────────────────────────────────────────────┘
```

## 📁 Project Structure

```
subscription-management-system/
├── phase1-console/                 # Phase 1: Console Application
│   ├── src/
│   │   └── com/subscription/
│   │       ├── Main.java
│   │       ├── model/
│   │       │   └── Subscription.java
│   │       └── manager/
│   │           └── SubscriptionManager.java
│   └── README.md
│
├── phase2-backend/                 # Phase 2: Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/subscription/
│   │   │   │   ├── SubscriptionApplication.java
│   │   │   │   ├── controller/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── model/
│   │   │   │   ├── exception/
│   │   │   │   └── dto/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   └── README.md
│
├── phase3-frontend/                # Phase 3: Web Frontend
│   ├── index.html
│   ├── css/
│   │   └── styles.css
│   ├── js/
│   │   ├── api.js
│   │   ├── ui.js
│   │   ├── validation.js
│   │   └── app.js
│   └── README.md
│
└── README.md                       # This file
```

## 🚀 Quick Start

**📖 Detailed Guides Available:**
- **[5-Minute Quick Start](QUICK_START.md)** - Fast setup guide
- **[Windows Setup Guide](WINDOWS_SETUP.md)** - Windows-specific help (Maven, MySQL, PATH issues)
- **[API Documentation](API_DOCUMENTATION.md)** - Complete API reference

### ⚠️ Windows Users: Maven Issue?

If `mvn` command is not recognized in PowerShell but works in CMD:
- **Quick Fix**: Use **Command Prompt (CMD)** instead of PowerShell
- **Permanent Fix**: See **[Windows Setup Guide](WINDOWS_SETUP.md)**

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Modern web browser
- Python 3 or Node.js (for serving frontend)

### Step 1: Run Phase 1 (Console Application)

```bash
cd phase1-console/src
javac com/subscription/Main.java
java com.subscription.Main
```

### Step 2: Set Up and Run Phase 2 (Backend)

1. **Start MySQL**:
```bash
# MySQL should be running on localhost:3306
# Default credentials: root/root
```

2. **Run Backend** (use CMD on Windows if Maven not in PowerShell):
```bash
cd phase2-backend
mvn clean install
mvn spring-boot:run
```

Backend will start on `http://localhost:8080`

### Step 3: Run Phase 3 (Frontend)

```bash
cd phase3-frontend
python -m http.server 3000
```

Open browser to `http://localhost:3000`

## 📊 Data Model

### Subscription Entity

| Field | Type | Description |
|-------|------|-------------|
| subscriptionId | Long | Auto-generated unique ID |
| subscriberName | String | Subscriber's name (required) |
| email | String | Email address (required, validated) |
| planType | String | Basic, Standard, or Premium (required) |
| subscriptionStartDate | LocalDate | Start date (required) |
| subscriptionEndDate | LocalDate | End date (required) |
| subscriptionStatus | String | Active, Expired, or Cancelled (required) |
| createdDateTime | LocalDateTime | Auto-generated timestamp |

## 🔌 API Endpoints

### Base URL
```
http://localhost:8080/api/subscriptions
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/subscriptions` | Create subscription |
| GET | `/api/subscriptions` | Get all subscriptions |
| GET | `/api/subscriptions/{id}` | Get subscription by ID |
| PUT | `/api/subscriptions/{id}` | Update subscription |
| DELETE | `/api/subscriptions/{id}` | Delete subscription |
| GET | `/api/subscriptions/search?name={name}` | Search by name |
| GET | `/api/subscriptions/filter?status={status}` | Filter by status |

### Example Request

**Create Subscription:**
```bash
curl -X POST http://localhost:8080/api/subscriptions \
  -H "Content-Type: application/json" \
  -d '{
    "subscriberName": "John Doe",
    "email": "john@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active"
  }'
```

## 🎨 UI Screenshots

### Desktop View
- Modern gradient background
- Card-based layout
- Smooth animations
- Professional styling

### Mobile View
- Fully responsive
- Touch-friendly buttons
- Horizontal scrolling table
- Optimized for small screens

## 🛠️ Technology Stack

### Phase 1: Console Application
- **Language**: Java 17
- **Collections**: ArrayList, HashMap
- **Design**: Object-Oriented Programming

### Phase 2: Backend
- **Framework**: Spring Boot 3.2.0
- **ORM**: Spring Data JPA / Hibernate
- **Database**: MySQL 8.0
- **Build Tool**: Maven
- **API**: RESTful with JSON

### Phase 3: Frontend
- **Markup**: HTML5
- **Styling**: CSS3 (Custom Properties, Flexbox, Grid)
- **Scripting**: Vanilla JavaScript (ES6+)
- **HTTP**: Fetch API
- **Fonts**: Google Fonts (Inter)

## ✅ Validation Rules

### Mandatory Fields
- Subscriber Name (not empty)
- Email (not empty, valid format)
- Plan Type (Basic, Standard, or Premium)
- Start Date
- End Date
- Status (Active, Expired, or Cancelled)

### Email Format
Must match pattern: `^[^\s@]+@[^\s@]+\.[^\s@]+$`

## 🎯 Key Features by Phase

### Phase 1: Console Application
- ✅ Menu-driven interface
- ✅ In-memory data storage
- ✅ ArrayList and HashMap usage
- ✅ Input validation
- ✅ Search and filter functionality
- ✅ Visual distinction for expired subscriptions

### Phase 2: Spring Boot Backend
- ✅ RESTful API endpoints
- ✅ MySQL database persistence
- ✅ MVC architecture
- ✅ Global exception handling
- ✅ Server-side validation
- ✅ CORS enabled
- ✅ Proper HTTP status codes

### Phase 3: Modern Frontend
- ✅ Modern, professional UI
- ✅ Smooth animations and transitions
- ✅ Fully responsive design
- ✅ Real-time search and filtering
- ✅ Client-side validation
- ✅ Dynamic form (add/edit modes)
- ✅ Visual feedback (alerts, loading states)
- ✅ No page reloads (SPA-like)

## 🔧 Configuration

### Backend Configuration
Edit `phase2-backend/src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/subscription_db
spring.datasource.username=root
spring.datasource.password=root

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Frontend Configuration
Edit `phase3-frontend/js/api.js`:

```javascript
const API_BASE_URL = 'http://localhost:8080/api/subscriptions';
```

## 🧪 Testing

### Manual Testing Checklist
- [ ] Create a new subscription
- [ ] View all subscriptions
- [ ] Update an existing subscription
- [ ] Delete a subscription
- [ ] Search by subscriber name
- [ ] Filter by status (Active, Expired, Cancelled)
- [ ] Validate required fields
- [ ] Validate email format
- [ ] Test expired subscription visual distinction
- [ ] Test responsive design on mobile
- [ ] Test error handling

### API Testing with cURL
See `phase2-backend/README.md` for detailed cURL examples.

## 🐛 Troubleshooting

### Backend Won't Start
- Check MySQL is running
- Verify database credentials
- Ensure port 8080 is available
- Check Java version (17+)

### Frontend Can't Connect
- Verify backend is running on port 8080
- Check CORS is enabled in backend
- Clear browser cache
- Check browser console for errors

### Database Issues
- Ensure MySQL is running
- Verify database exists (auto-created if not)
- Check credentials in application.properties
- Review Hibernate logs for SQL errors

## 📚 Learning Objectives

This project demonstrates:
1. **Progressive Enhancement**: From console to web application
2. **Full-Stack Development**: Frontend, backend, and database
3. **RESTful API Design**: Proper HTTP methods and status codes
4. **MVC Architecture**: Separation of concerns
5. **Data Persistence**: From in-memory to database
6. **Modern Web Design**: Responsive, animated, professional UI
7. **Validation**: Client-side and server-side
8. **Error Handling**: Graceful error management
9. **User Experience**: Smooth interactions and feedback

## 🎓 Educational Value

### For Beginners
- Learn Java basics with Phase 1
- Understand collections (ArrayList, HashMap)
- Practice object-oriented programming

### For Intermediate Developers
- Master Spring Boot framework
- Learn REST API development
- Understand JPA/Hibernate ORM
- Practice MVC architecture

### For Advanced Developers
- Build complete full-stack applications
- Implement modern UI/UX patterns
- Master responsive design
- Create smooth animations with CSS

## 🚀 Future Enhancements

### Potential Features
- [ ] User authentication and authorization
- [ ] Role-based access control
- [ ] Email notifications for expiring subscriptions
- [ ] Dashboard with statistics and charts
- [ ] Export data to CSV/PDF
- [ ] Bulk operations
- [ ] Advanced filtering (date ranges, multiple criteria)
- [ ] Sorting by column headers
- [ ] Pagination for large datasets
- [ ] Dark mode toggle
- [ ] Internationalization (i18n)
- [ ] Unit and integration tests
- [ ] Docker containerization
- [ ] CI/CD pipeline

## 📝 License

This is an educational project created for learning purposes.

## 👥 Contributing

This is a learning project. Feel free to fork and experiment!

## 📞 Support

For issues or questions:
1. Check the README files in each phase directory
2. Review the troubleshooting section
3. Check browser/server console logs
4. Verify all prerequisites are installed

## 🎉 Acknowledgments

- Spring Boot documentation
- MySQL documentation
- Modern web design principles
- Tailwind CSS for color inspiration
- Google Fonts for typography

---

**Built with ❤️ for learning and demonstration purposes**

## 🏁 Getting Started Checklist

- [ ] Install Java 17+
- [ ] Install Maven
- [ ] Install MySQL
- [ ] Clone/download the project
- [ ] Run Phase 1 console app
- [ ] Set up MySQL database
- [ ] Run Phase 2 backend
- [ ] Run Phase 3 frontend
- [ ] Test all CRUD operations
- [ ] Explore the code and learn!

**Happy coding! 🚀**
