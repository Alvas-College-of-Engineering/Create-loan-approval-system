@echo off
REM Build script for Loan Approval System - Web
cd /d "%~dp0"

echo ========================================
echo Loan Approval System - Web Build
echo ========================================
echo.

set "MVN=mvn"
set "PROJECT_ROOT=%CD%"

REM Use system Maven if available; otherwise use the project-local Maven copy.
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    if exist ".tools\apache-maven-3.9.9\bin\mvn.cmd" (
        set "MVN=%PROJECT_ROOT%\.tools\apache-maven-3.9.9\bin\mvn.cmd"
    ) else (
        echo Error: Maven is not installed or not in PATH
        echo Please install Maven from: https://maven.apache.org/download.cgi
        echo Or add Maven under .tools\apache-maven-3.9.9
        echo.
        pause
        exit /b 1
    )
)

echo Building with Maven...
cd web
call "%MVN%" clean package -DskipTests

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Build Successful!
    echo ========================================
    echo.
    echo To run the application, execute:
    echo   run-web.bat
    echo.
    pause
) else (
    echo.
    echo ========================================
    echo Build Failed!
    echo ========================================
    echo.
    pause
    exit /b 1
)
