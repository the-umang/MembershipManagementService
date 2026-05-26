#!/bin/bash

echo "Compiling FirstClub Membership Management System..."

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
javac -d bin -sourcepath src src/com/firstclub/*.java \
    src/com/firstclub/model/*.java \
    src/com/firstclub/service/*.java \
    src/com/firstclub/controller/*.java \
    src/com/firstclub/factory/*.java \
    src/com/firstclub/builder/*.java \
    src/com/firstclub/strategy/*.java \
    src/com/firstclub/observer/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo "Run './run.sh' to execute the program"
else
    echo "✗ Compilation failed"
    exit 1
fi
