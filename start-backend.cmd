@echo off
echo ========================================
echo  Subscription Management System
echo  Starting Backend Server
echo ========================================
echo.

REM Check if Maven is available
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven not found in PATH!
    echo.
    echo Please do ONE of the following:
    echo   1. Use Command Prompt ^(CMD^) instead of PowerShell
    echo   2. Add Maven to your PATH - see WINDOWS_SETUP.md
    echo   3. Use full path: "C:\Program Files\apache-maven-3.9.13\bin\mvn.cmd"
    echo.
    pause
    exit /b 1
)

REM Check if in correct directory
if not exist "pom.xml" (
    echo ERROR: pom.xml not found!
    echo.
    echo Please run this script from the phase2-backend directory:
    echo   cd phase2-backend
    echo   start-backend.cmd
    echo.
    pause
    exit /b 1
)

echo Checking Maven version...
mvn --version
echo.

echo Building project...
echo This may take a few minutes on first run...
echo.
mvn clean install

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Build failed!
    echo Check the error messages above.
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo  Build successful!
echo  Starting Spring Boot application...
echo ========================================
echo.
echo Backend will be available at: http://localhost:8080
echo Press Ctrl+C to stop the server
echo.

mvn spring-boot:run
