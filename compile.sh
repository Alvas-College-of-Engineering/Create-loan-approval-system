#!/bin/bash

# Compilation script for Loan Approval System

echo "========================================"
echo "Loan Approval System - Compilation"
echo "========================================"
echo ""

# Create bin directory if it doesn't exist
mkdir -p bin

# Download SQLite JDBC if not exists
if [ ! -f lib/sqlite-jdbc.jar ]; then
    echo "Downloading SQLite JDBC driver..."
    mkdir -p lib
    curl -L -o lib/sqlite-jdbc.jar "https://github.com/xerial/sqlite-jdbc/releases/download/3.41.2.1/sqlite-jdbc-3.41.2.1.jar"
fi

# Compile all Java files
echo "Compiling Java source files..."
javac -cp "lib/*" -d bin src/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "========================================"
    echo "Compilation Successful!"
    echo "========================================"
    echo ""
    echo "To run the application, execute:"
    echo "  bash run.sh"
    echo ""
else
    echo ""
    echo "========================================"
    echo "Compilation Failed!"
    echo "========================================"
    echo ""
fi
