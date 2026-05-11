@echo off
REM Compilation script for Loan Approval System

echo ========================================
echo Loan Approval System - Compilation
echo ========================================
echo.

REM Check if bin directory exists
if not exist bin mkdir bin

REM Download SQLite JDBC if not exists
if not exist lib\sqlite-jdbc.jar (
    echo Downloading SQLite JDBC driver...
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://github.com/xerial/sqlite-jdbc/releases/download/3.41.2.1/sqlite-jdbc-3.41.2.1.jar', 'lib\sqlite-jdbc.jar')"
)

REM Compile all Java files
echo Compiling Java source files...
javac -cp "lib\*" -d bin src\*.java

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Compilation Successful!
    echo ========================================
    echo.
    echo To run the application, execute:
    echo   run.bat
    echo.
) else (
    echo.
    echo ========================================
    echo Compilation Failed!
    echo ========================================
    echo.
    pause
)
