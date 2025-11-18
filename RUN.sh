#!/bin/bash

# Student Attendance Manager - Automatic Build and Run Script (Mac/Linux)

echo ""
echo "===================================================="
echo "   Student Attendance Manager - Auto Run"
echo "===================================================="
echo ""

# Change to project directory
cd "$(dirname "$0")"

echo "[1/3] Compiling Java files..."
javac -cp "lib/mysql-connector-j-9.5.0.jar" src/*.java -d bin

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Compilation failed!"
    echo "Make sure:"
    echo "- Java is installed (java -version)"
    echo "- All files are in the correct folders"
    echo "- mysql-connector-j-9.5.0.jar is in lib folder"
    echo ""
    read -p "Press Enter to exit..."
    exit 1
fi

echo "[2/3] Compilation successful!"
echo "[3/3] Launching application..."
echo ""

# Run the application
java -cp "lib/mysql-connector-j-9.5.0.jar:bin" App

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Application failed to run!"
    echo "Make sure:"
    echo "- MySQL Server is running"
    echo "- Database credentials are correct in src/DatabaseConnection.java"
    echo "- Database 'student_attendance_db' exists"
    echo ""
    read -p "Press Enter to exit..."
    exit 1
fi
