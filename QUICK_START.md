# Quick Start Guide

Get the Subscription Management System up and running in minutes!

## 🎯 What You'll Build

A complete full-stack subscription management application with:
- ✅ Beautiful, animated web interface
- ✅ RESTful API backend
- ✅ MySQL database
- ✅ Full CRUD operations
- ✅ Search and filter functionality

## ⚡ 5-Minute Setup

### Step 1: Prerequisites Check

Make sure you have:
```bash
# Check Java version (need 17+)
java -version

# Check Maven
mvn -version

# Check MySQL is running
mysql --version

# Check Python (for frontend server)
python --version
```

**⚠️ Windows PowerShell Maven Issue?**

If `mvn` command is not recognized in PowerShell but works in CMD:

**Quick Fix - Use CMD Instead:**
1. Open Command Prompt (CMD) instead of PowerShell
2. Navigate to your project folder: `cd C:\Users\acer\path\to\project`
3. Run Maven commands there

**OR Fix PowerShell PATH:**
1. Open PowerShell as Administrator
2. Run (replace with your Maven path):
```powershell
[Environment]::SetEnvironmentVariable("Path", $env:Path + ";C:\Program Files\apache-maven-3.9.13\bin", "User")
```
3. Close and reopen PowerShell
4. Test: `mvn --version`

### Step 2: Start MySQL

```bash
# Start MySQL service
# Windows: Start MySQL service from Services
# Mac: brew services start mysql
# Linux: sudo systemctl start mysql

# Login to MySQL
mysql -u root -p

# Create database (optional - auto-created by app)
CREATE DATABASE subscription_db;
```

### Step 3: Start Backend (2 minutes)

```bash
# Navigate to backend
cd phase2-backend

# Build and run
mvn clean install
mvn spring-boot:run
```

Wait for: `Subscription Management Backend Started` message

Backend is now running on `http://localhost:8080`

### Step 4: Start Frontend (1 minute)

Open a new terminal:

```bash
# Navigate to frontend
cd phase3-frontend

# Start server
python -m http.server 3000
```

### Step 5: Open Browser

Navigate to: `http://localhost:3000`

🎉 **You're done!** Start managing subscriptions!

## 🎮 Try It Out

### Create Your First Subscription

1. Fill in the form:
   - **Name**: John Doe
   - **Email**: john@example.com
   - **Plan**: Premium
   - **Start Date**: Today's date
   - **End Date**: One year from today
   - **Status**: Active

2. Click "Save Subscription"

3. Watch it appear in the table with a smooth animation!

### Test Search

1. Type "john" in the search box
2. See instant filtering

### Test Filter

1. Select "Active" from the status filter
2. See only active subscriptions

### Edit a Subscription

1. Click the "Edit" button on any row
2. Modify the details
3. Click "Update Subscription"

### Delete a Subscription

1. Click the "Delete" button
2. Confirm the deletion
3. Watch it disappear with animation

## 🐛 Troubleshooting

### Backend Won't Start

**Error**: `Port 8080 already in use`
```bash
# Find and kill the process using port 8080
# Windows:
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Mac/Linux:
lsof -ti:8080 | xargs kill -9
```

**Error**: `Cannot connect to database`
```bash
# Check MySQL is running
# Update credentials in phase2-backend/src/main/resources/application.properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Frontend Can't Connect

**Error**: `Cannot connect to backend server`

1. Verify backend is running: `http://localhost:8080/api/subscriptions`
2. Check browser console for CORS errors
3. Ensure backend has `@CrossOrigin(origins = "*")` in controller

### Port 3000 Already in Use

```bash
# Use a different port
python -m http.server 8000

# Then open: http://localhost:8000
```

## 📱 Test on Mobile

1. Find your computer's IP address:
```bash
# Windows
ipconfig

# Mac/Linux
ifconfig
```

2. On your mobile device, navigate to:
```
http://YOUR_IP_ADDRESS:3000
```

3. Test the responsive design!

## 🎨 Customize

### Change Colors

Edit `phase3-frontend/css/styles.css`:
```css
:root {
    --primary-color: #your-color;
    --secondary-color: #your-color;
}
```

### Change Backend Port

Edit `phase2-backend/src/main/resources/application.properties`:
```properties
server.port=9090
```

Then update `phase3-frontend/js/api.js`:
```javascript
const API_BASE_URL = 'http://localhost:9090/api/subscriptions';
```

## 📚 Next Steps

1. **Explore Phase 1**: Try the console application
   ```bash
   cd phase1-console/src
   javac com/subscription/Main.java
   java com.subscription.Main
   ```

2. **Read the Documentation**: Check README files in each phase

3. **Experiment**: Modify the code and see what happens!

4. **Add Features**: Try implementing:
   - Sorting by column
   - Pagination
   - Export to CSV
   - Dark mode

## 🎓 Learning Path

### Beginner
1. Start with Phase 1 (Console App)
2. Understand the data model
3. Learn CRUD operations

### Intermediate
1. Study Phase 2 (Backend)
2. Learn Spring Boot basics
3. Understand REST APIs
4. Practice with Postman/cURL

### Advanced
1. Analyze Phase 3 (Frontend)
2. Study the animations
3. Understand responsive design
4. Modify and enhance

## 💡 Tips

1. **Keep terminals open**: You need both backend and frontend running
2. **Check console logs**: Errors appear in browser console and terminal
3. **Use browser DevTools**: Inspect network requests and responses
4. **Test incrementally**: Test each feature as you build
5. **Read error messages**: They usually tell you exactly what's wrong

## 🚀 Production Deployment

### Backend
```bash
# Build JAR
cd phase2-backend
mvn clean package

# Run JAR
java -jar target/subscription-backend-1.0.0.jar
```

### Frontend
- Deploy to any static hosting (Netlify, Vercel, GitHub Pages)
- Update API_BASE_URL to your backend URL

### Database
- Use a production MySQL instance
- Update connection string in application.properties
- Enable SSL for security

## 📞 Need Help?

1. Check the main README.md
2. Review phase-specific README files
3. Check browser console for errors
4. Check backend terminal for errors
5. Verify all services are running

## 🎉 Success Checklist

- [ ] Backend starts without errors
- [ ] Frontend loads in browser
- [ ] Can create a subscription
- [ ] Can view all subscriptions
- [ ] Can edit a subscription
- [ ] Can delete a subscription
- [ ] Can search by name
- [ ] Can filter by status
- [ ] Animations are smooth
- [ ] Responsive on mobile

**All checked? Congratulations! You're ready to explore and learn! 🎊**

---

**Happy coding! If you get stuck, remember: every error is a learning opportunity! 💪**
