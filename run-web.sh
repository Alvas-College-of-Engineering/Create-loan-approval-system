#!/bin/bash

# Run script for Loan Approval System - Web
cd "$(dirname "$0")"

echo "========================================"
echo "Loan Approval System - Web Starting"
echo "========================================"
echo ""

if [ ! -f "web/target/loan-approval-system-web-1.0.0.jar" ]; then
    echo "Error: Application JAR not found!"
    echo "Please run bash build-web.sh first."
    exit 1
fi

echo "Starting Spring Boot application..."
echo "Server will run on: http://localhost:8080"
echo ""

java -jar web/target/loan-approval-system-web-1.0.0.jar
