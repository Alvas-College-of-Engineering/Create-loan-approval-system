#!/bin/bash

# Build script for Loan Approval System - Web
cd "$(dirname "$0")"

echo "========================================"
echo "Loan Approval System - Web Build"
echo "========================================"
echo ""

MVN="mvn"
PROJECT_ROOT="$(pwd)"

# Use system Maven if available; otherwise use the project-local Maven copy.
if ! command -v mvn &> /dev/null; then
    if [ -x ".tools/apache-maven-3.9.9/bin/mvn" ]; then
        MVN="$PROJECT_ROOT/.tools/apache-maven-3.9.9/bin/mvn"
    else
        echo "Error: Maven is not installed or not in PATH"
        echo "Please install Maven from: https://maven.apache.org/download.cgi"
        echo "Or add Maven under .tools/apache-maven-3.9.9"
        echo ""
        exit 1
    fi
fi

echo "Building with Maven..."
cd web
"$MVN" clean package -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "========================================"
    echo "Build Successful!"
    echo "========================================"
    echo ""
    echo "To run the application, execute:"
    echo "  bash run-web.sh"
    echo ""
else
    echo ""
    echo "========================================"
    echo "Build Failed!"
    echo "========================================"
    echo ""
    exit 1
fi
