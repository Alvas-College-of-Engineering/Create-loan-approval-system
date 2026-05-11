@echo off
REM Run script for Loan Approval System

echo ========================================
echo Loan Approval System - Starting
echo ========================================
echo.

if not exist bin (
    echo Error: Application not compiled yet!
    echo Please run compile.bat first.
    pause
    exit /b 1
)

if not exist lib\sqlite-jdbc.jar (
    echo Error: SQLite JDBC driver not found!
    echo Please run compile.bat first.
    pause
    exit /b 1
)

REM Run the application
java -cp "lib\*;bin" LoanApprovalApplication

if %errorlevel% neq 0 (
    echo.
    echo Error running application!
    pause
)
