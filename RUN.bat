@echo off
REM Student Attendance Manager - Automatic Build and Run Script (Windows)

echo.
echo ====================================================
echo   Student Attendance Manager - Auto Run
echo ====================================================
echo.

REM Change to project directory
cd /d "%~dp0"

echo [1/3] Compiling Java files...
javac -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java -d bin

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Make sure:
    echo - Java is installed (java -version)
    echo - All files are in the correct folders
    echo - mysql-connector-j-9.5.0.jar is in lib folder
    echo.
    pause
    exit /b 1
)

echo [2/3] Compilation successful!
echo [3/3] Launching application...
echo.

REM Run the application
java -cp "lib\mysql-connector-j-9.5.0.jar;bin" App

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Application failed to run!
    echo Make sure:
    echo - MySQL Server is running
    echo - Database credentials are correct in src/DatabaseConnection.java
    echo - Database 'student_attendance_db' exists
    echo.
    pause
    exit /b 1
)

pause
