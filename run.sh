#!/bin/bash

# Run script for Loan Approval System

echo "========================================"
echo "Loan Approval System - Starting"
echo "========================================"
echo ""

if [ ! -d bin ]; then
    echo "Error: Application not compiled yet!"
    echo "Please run compile.sh first."
    exit 1
fi

if [ ! -f lib/sqlite-jdbc.jar ]; then
    echo "Error: SQLite JDBC driver not found!"
    echo "Please run compile.sh first."
    exit 1
fi

# Run the application
java -cp "lib/*:bin" LoanApprovalApplication

if [ $? -ne 0 ]; then
    echo ""
    echo "Error running application!"
fi
