@echo off
echo ========================================
echo  Subscription Management System
echo  Starting Frontend Server
echo ========================================
echo.

REM Check if Python is available
where python >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Python not found in PATH!
    echo.
    echo Please install Python from: https://www.python.org/downloads/
    echo Make sure to check "Add Python to PATH" during installation
    echo.
    echo Alternatively, try: py -m http.server 3000
    echo.
    pause
    exit /b 1
)

REM Check if in correct directory
if not exist "index.html" (
    echo ERROR: index.html not found!
    echo.
    echo Please run this script from the phase3-frontend directory:
    echo   cd phase3-frontend
    echo   start-frontend.cmd
    echo.
    pause
    exit /b 1
)

echo Checking Python version...
python --version
echo.

echo ========================================
echo  Starting web server on port 3000...
echo ========================================
echo.
echo Frontend will be available at: http://localhost:3000
echo.
echo IMPORTANT: Make sure backend is running on port 8080!
echo.
echo Press Ctrl+C to stop the server
echo.

python -m http.server 3000
