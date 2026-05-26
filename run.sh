#!/bin/bash

if [ ! -d "bin" ]; then
    echo "Error: bin directory not found. Please run './compile.sh' first"
    exit 1
fi

echo "Running FirstClub Membership Management System..."
echo "=================================================="
echo ""

java -cp bin com.firstclub.Driver
