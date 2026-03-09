# Windows Setup Guide

Complete guide for setting up the Subscription Management System on Windows.

## 🪟 Windows-Specific Instructions

### Maven Not Recognized in PowerShell

**Problem**: `mvn` works in CMD but not in PowerShell

**Why**: PowerShell doesn't automatically expand `%MAVEN_HOME%` environment variables like CMD does.

### Solution 1: Use Command Prompt (Easiest)

1. Press `Win + R`
2. Type `cmd` and press Enter
3. Navigate to your project:
```cmd
cd C:\Users\acer\path\to\subscription-management-system
```
4. Run Maven commands:
```cmd
cd phase2-backend
mvn clean install
mvn spring-boot:run
```

### Solution 2: Fix PowerShell PATH (Permanent Fix)

**Step 1: Find Maven Installation Path**
```cmd
# In CMD, run:
echo %MAVEN_HOME%
```
This will show something like: `C:\Program Files\apache-maven-3.9.13`

**Step 2: Add to PowerShell PATH**

Open PowerShell as Administrator:
```powershell
# Replace with YOUR actual Maven path
$mavenPath = "C:\Program Files\apache-maven-3.9.13\bin"

# Add to User PATH
[Environment]::SetEnvironmentVariable(
    "Path",
    [Environment]::GetEnvironmentVariable("Path", "User") + ";$mavenPath",
    "User"
)
```

**Step 3: Restart PowerShell**
- Close all PowerShell windows
- Open a new PowerShell window
- Test: `mvn --version`

### Solution 3: Use Full Path (Quick Workaround)

Instead of `mvn`, use the full path:
```powershell
& "C:\Program Files\apache-maven-3.9.13\bin\mvn.cmd" --version
& "C:\Program Files\apache-maven-3.9.13\bin\mvn.cmd" clean install
```

## 🗄️ MySQL Setup on Windows

### Install MySQL

1. Download MySQL Installer: https://dev.mysql.com/downloads/installer/
2. Run installer and choose "Developer Default"
3. Set root password (remember this!)
4. Complete installation

### Start MySQL Service

**Option 1: Services App**
1. Press `Win + R`
2. Type `services.msc` and press Enter
3. Find "MySQL80" service
4. Right-click → Start

**Option 2: Command Line (Admin)**
```cmd
net start MySQL80
```

### Create Database

1. Open MySQL Command Line Client (from Start Menu)
2. Enter your root password
3. Run:
```sql
CREATE DATABASE subscription_db;
SHOW DATABASES;
EXIT;
```

### Configure Backend Connection

Edit `phase2-backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/subscription_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD_HERE
```

## ☕ Java Setup on Windows

### Verify Java Installation

```cmd
java -version
```

Should show Java 17 or higher.

### If Java Not Found

1. Download JDK 21: https://www.oracle.com/java/technologies/downloads/#jdk21-windows
2. Install (note installation path)
3. Add to PATH:

**PowerShell (Admin):**
```powershell
$javaPath = "C:\Program Files\Java\jdk-21\bin"
[Environment]::SetEnvironmentVariable(
    "Path",
    [Environment]::GetEnvironmentVariable("Path", "User") + ";$javaPath",
    "User"
)
```

4. Set JAVA_HOME:
```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-21", "User")
```

5. Restart terminal and test: `java -version`

## 🐍 Python Setup on Windows

### Install Python

1. Download: https://www.python.org/downloads/
2. **Important**: Check "Add Python to PATH" during installation
3. Complete installation

### Verify Installation

```cmd
python --version
```

### If Python Not Found

Try:
```cmd
py --version
```

If `py` works but `python` doesn't, use `py` instead:
```cmd
py -m http.server 3000
```

## 🚀 Running the Project on Windows

### Easy Way: Use Batch Scripts

We've included helper scripts to make starting the project easier:

**Terminal 1 - Backend:**
```cmd
cd phase2-backend
start-backend.cmd
```

**Terminal 2 - Frontend:**
```cmd
cd phase3-frontend
start-frontend.cmd
```

The scripts will:
- Check if required tools are installed
- Show helpful error messages if something is missing
- Build and start the servers automatically

### Manual Way: Step-by-Step with CMD

**Terminal 1 - Backend:**
```cmd
cd C:\Users\acer\path\to\subscription-management-system\phase2-backend
mvn clean install
mvn spring-boot:run
```

Wait for: "Subscription Management Backend Started"

**Terminal 2 - Frontend:**
```cmd
cd C:\Users\acer\path\to\subscription-management-system\phase3-frontend
python -m http.server 3000
```

**Browser:**
Open: http://localhost:3000

### Step-by-Step with PowerShell (After PATH Fix)

**Terminal 1 - Backend:**
```powershell
cd C:\Users\acer\path\to\subscription-management-system\phase2-backend
mvn clean install
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```powershell
cd C:\Users\acer\path\to\subscription-management-system\phase3-frontend
python -m http.server 3000
```

## 🔧 Common Windows Issues

### Issue 1: Port Already in Use

**Error**: `Port 8080 is already in use`

**Fix:**
```cmd
# Find process using port 8080
netstat -ano | findstr :8080

# Kill the process (replace PID with actual number)
taskkill /PID 1234 /F
```

### Issue 2: MySQL Connection Failed

**Error**: `Communications link failure`

**Fixes:**
1. Check MySQL is running:
```cmd
net start MySQL80
```

2. Verify credentials in `application.properties`

3. Test connection:
```cmd
mysql -u root -p
```

### Issue 3: Permission Denied

**Error**: `Access is denied`

**Fix**: Run terminal as Administrator
- Right-click CMD or PowerShell
- Select "Run as administrator"

### Issue 4: Firewall Blocking

**Error**: Frontend can't connect to backend

**Fix:**
1. Open Windows Defender Firewall
2. Click "Allow an app through firewall"
3. Add Java and Python

### Issue 5: Long Path Names

**Error**: `The filename or extension is too long`

**Fix**: Move project closer to root
```cmd
# Instead of:
C:\Users\acer\Documents\Projects\Java\SpringBoot\subscription-management-system

# Use:
C:\Projects\subscription-app
```

## 📝 Quick Reference Commands

### CMD Commands
```cmd
# Navigate
cd path\to\folder
cd ..                    # Go up one level
dir                      # List files

# Maven
mvn clean install        # Build project
mvn spring-boot:run      # Run Spring Boot
mvn --version            # Check Maven version

# MySQL
net start MySQL80        # Start MySQL
net stop MySQL80         # Stop MySQL
mysql -u root -p         # Login to MySQL

# Python
python -m http.server 3000   # Start web server
python --version             # Check Python version

# Network
netstat -ano | findstr :8080  # Find process on port
taskkill /PID 1234 /F         # Kill process
ipconfig                      # Show IP address
```

### PowerShell Commands
```powershell
# Navigate
cd path\to\folder
cd ..                    # Go up one level
ls                       # List files (or dir)

# Maven (after PATH fix)
mvn clean install
mvn spring-boot:run
mvn --version

# MySQL
Start-Service MySQL80    # Start MySQL
Stop-Service MySQL80     # Stop MySQL

# Python
python -m http.server 3000
python --version

# Network
Get-NetTCPConnection -LocalPort 8080  # Find process on port
Stop-Process -Id 1234 -Force          # Kill process
ipconfig                              # Show IP address
```

## 🎯 Recommended Setup for Windows

1. **Use CMD for Maven commands** (simplest)
2. **Use PowerShell for everything else** (modern)
3. **Install Windows Terminal** (better experience)
   - Download from Microsoft Store
   - Supports tabs and better colors

## 🆘 Still Having Issues?

### Check Environment Variables

**CMD:**
```cmd
echo %JAVA_HOME%
echo %MAVEN_HOME%
echo %PATH%
```

**PowerShell:**
```powershell
$env:JAVA_HOME
$env:MAVEN_HOME
$env:Path -split ';'
```

### Verify All Tools

Create a test script `check-setup.cmd`:
```cmd
@echo off
echo Checking Java...
java -version
echo.

echo Checking Maven...
mvn -version
echo.

echo Checking MySQL...
mysql --version
echo.

echo Checking Python...
python --version
echo.

echo All checks complete!
pause
```

Run it to verify everything is installed correctly.

## 📚 Additional Resources

- **Java**: https://docs.oracle.com/en/java/
- **Maven**: https://maven.apache.org/guides/
- **MySQL**: https://dev.mysql.com/doc/
- **Spring Boot**: https://spring.io/guides
- **Windows Terminal**: https://aka.ms/terminal

## ✅ Success Checklist

- [ ] Java installed and in PATH
- [ ] Maven installed and working (in CMD at minimum)
- [ ] MySQL installed and running
- [ ] Python installed and in PATH
- [ ] Can navigate to project folder
- [ ] Backend starts successfully
- [ ] Frontend serves successfully
- [ ] Can access http://localhost:3000

**All checked? You're ready to go! 🎉**

---

**Pro Tip**: Bookmark this page for quick reference when setting up on other Windows machines!
