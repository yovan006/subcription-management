# Backend Troubleshooting Guide

Common issues and solutions for the Spring Boot backend.

## Maven Issues

### Maven Not Recognized (Windows PowerShell)

**Error**: `mvn : The term 'mvn' is not recognized...`

**Solution**:
1. **Use CMD instead**: Open Command Prompt instead of PowerShell
2. **Or fix PATH**: See [WINDOWS_SETUP.md](../WINDOWS_SETUP.md)
3. **Or use script**: Run `start-backend.cmd` from phase2-backend folder

### Maven Build Fails

**Error**: `Failed to execute goal...`

**Solutions**:
```bash
# Clear Maven cache
mvn clean

# Delete .m2 repository and rebuild
rm -rf ~/.m2/repository  # Linux/Mac
rmdir /s /q %USERPROFILE%\.m2\repository  # Windows

# Rebuild
mvn clean install -U
```

## Database Issues

### Cannot Connect to Database

**Error**: `Communications link failure`

**Check 1: MySQL Running?**
```bash
# Windows
net start MySQL80

# Mac
brew services start mysql

# Linux
sudo systemctl start mysql
```

**Check 2: Correct Credentials?**

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_ACTUAL_PASSWORD
```

**Check 3: Database Exists?**
```sql
mysql -u root -p
SHOW DATABASES;
CREATE DATABASE IF NOT EXISTS subscription_db;
```

**Check 4: Port Correct?**
```properties
# Default MySQL port is 3306
spring.datasource.url=jdbc:mysql://localhost:3306/subscription_db
```

### Table Not Found

**Error**: `Table 'subscription_db.subscriptions' doesn't exist`

**Solution**: Let Hibernate create it automatically
```properties
# In application.properties
spring.jpa.hibernate.ddl-auto=update
```

Then restart the backend.

### Access Denied for User

**Error**: `Access denied for user 'root'@'localhost'`

**Solution**: Reset MySQL password
```bash
# Login to MySQL
mysql -u root -p

# Change password
ALTER USER 'root'@'localhost' IDENTIFIED BY 'newpassword';
FLUSH PRIVILEGES;
```

Update `application.properties` with new password.

## Port Issues

### Port 8080 Already in Use

**Error**: `Port 8080 is already in use`

**Solution 1: Kill the process**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Mac/Linux
lsof -ti:8080 | xargs kill -9
```

**Solution 2: Use different port**

Edit `application.properties`:
```properties
server.port=9090
```

Don't forget to update frontend API URL!

## Build Issues

### Java Version Mismatch

**Error**: `invalid target release: 17`

**Solution**: Install Java 17 or higher
```bash
# Check current version
java -version

# Should show 17 or higher
```

Update `pom.xml` if needed:
```xml
<properties>
    <java.version>17</java.version>
</properties>
```

### Dependency Download Fails

**Error**: `Could not resolve dependencies`

**Solutions**:
```bash
# Use different Maven repository
mvn clean install -DskipTests -U

# Or add mirror to ~/.m2/settings.xml
```

## Runtime Issues

### Application Starts But Crashes

**Check logs**: Look for stack traces in console

**Common causes**:
1. Database connection failed
2. Port already in use
3. Missing dependencies
4. Configuration errors

### Endpoints Return 404

**Error**: `404 Not Found` for `/api/subscriptions`

**Check**:
1. Application started successfully?
2. Using correct URL: `http://localhost:8080/api/subscriptions`
3. Controller has `@RestController` annotation?
4. Method has `@GetMapping` or similar?

**Test**:
```bash
curl http://localhost:8080/api/subscriptions
```

### CORS Errors

**Error**: `Access to fetch blocked by CORS policy`

**Solution**: Add `@CrossOrigin` to controller
```java
@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin(origins = "*")
public class SubscriptionController {
    // ...
}
```

## Validation Issues

### Validation Not Working

**Error**: Validation annotations ignored

**Check**:
1. `spring-boot-starter-validation` in pom.xml?
2. `@Valid` annotation on controller parameters?
3. Validation annotations on entity fields?

**Example**:
```java
@PostMapping
public ResponseEntity<Subscription> create(@Valid @RequestBody Subscription subscription) {
    // ...
}
```

## Testing Issues

### Tests Fail

**Error**: Tests fail during `mvn clean install`

**Quick fix**: Skip tests
```bash
mvn clean install -DskipTests
```

**Proper fix**: Check test configuration
- H2 database in test dependencies?
- Test application.properties configured?
- Mock objects set up correctly?

## Performance Issues

### Slow Startup

**Causes**:
- First time: Maven downloading dependencies
- Database connection timeout
- Too many entities to scan

**Solutions**:
```properties
# Reduce startup time
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false
```

### Slow Queries

**Solution**: Add database indexes
```sql
CREATE INDEX idx_subscriber_name ON subscriptions(subscriber_name);
CREATE INDEX idx_status ON subscriptions(subscription_status);
```

## Logging Issues

### Too Many Logs

**Solution**: Adjust log levels in `application.properties`
```properties
logging.level.root=WARN
logging.level.com.subscription=INFO
logging.level.org.springframework=WARN
logging.level.org.hibernate=WARN
```

### Not Enough Logs

**Solution**: Enable debug logging
```properties
logging.level.com.subscription=DEBUG
spring.jpa.show-sql=true
```

## Configuration Issues

### Properties Not Loading

**Check**:
1. File named exactly `application.properties`?
2. Located in `src/main/resources/`?
3. No syntax errors in properties file?

**Test**:
```java
@Value("${spring.datasource.url}")
private String dbUrl;

System.out.println("DB URL: " + dbUrl);
```

## Deployment Issues

### JAR File Won't Run

**Error**: `no main manifest attribute`

**Solution**: Check pom.xml has Spring Boot plugin
```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

Build and run:
```bash
mvn clean package
java -jar target/subscription-backend-1.0.0.jar
```

## Quick Diagnostic Commands

### Check Everything
```bash
# Java version
java -version

# Maven version
mvn --version

# MySQL status
mysql --version
mysql -u root -p -e "SHOW DATABASES;"

# Test backend
curl http://localhost:8080/api/subscriptions

# Check port
netstat -an | findstr :8080  # Windows
lsof -i :8080                # Mac/Linux
```

### Full Reset
```bash
# Stop backend (Ctrl+C)

# Clean build
mvn clean

# Delete target folder
rm -rf target

# Rebuild
mvn clean install

# Restart
mvn spring-boot:run
```

## Still Stuck?

### Collect Information
1. Java version: `java -version`
2. Maven version: `mvn --version`
3. MySQL version: `mysql --version`
4. Error message (full stack trace)
5. What you were trying to do
6. What you expected to happen
7. What actually happened

### Check These Files
- `pom.xml` - Dependencies correct?
- `application.properties` - Configuration correct?
- Console output - Any error messages?
- MySQL logs - Connection issues?

### Common Mistakes
- ❌ Wrong MySQL password
- ❌ MySQL not running
- ❌ Wrong port number
- ❌ Missing dependencies
- ❌ Java version too old
- ❌ Running from wrong directory

### Success Checklist
- [ ] Java 17+ installed
- [ ] Maven working (in CMD at minimum)
- [ ] MySQL running
- [ ] Database created
- [ ] Credentials correct in application.properties
- [ ] Port 8080 available
- [ ] No errors in console
- [ ] Can access http://localhost:8080/api/subscriptions

**All checked? Backend should be working! 🎉**

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Maven Troubleshooting](https://maven.apache.org/guides/mini/guide-troubleshooting.html)

---

**Remember**: Most issues are configuration-related. Double-check your application.properties file!
