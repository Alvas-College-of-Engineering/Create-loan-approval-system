@echo off
REM Run script for Loan Approval System - Web
cd /d "%~dp0"

echo ========================================
echo Loan Approval System - Web Starting
echo ========================================
echo.

if not exist "web\target\loan-approval-system-web-1.0.0.jar" (
    echo Error: Application JAR not found!
    echo Please run build-web.bat first.
    pause
    exit /b 1
)

echo Starting Spring Boot application...
echo Server will run on: http://localhost:8080
echo.

java -jar web\target\loan-approval-system-web-1.0.0.jar

pause
