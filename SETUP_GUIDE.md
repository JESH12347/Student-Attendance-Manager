# Student Attendance Manager - Complete Setup Guide

## 📋 Overview
This is a complete JavaFX + MySQL project for managing student attendance. It includes teacher and student interfaces with advanced features like alerts, reports, and smart insights.

## 🎯 SDG Mapping
**Sustainable Development Goal 4 – Quality Education**
- Automated attendance reduces manual errors
- Enables better student monitoring
- Supports early intervention for at-risk students
- Promotes data-driven education management

---

## 📁 Project Structure

```
StudentAttendaceManager/
│
├── .vscode/
│   ├── launch.json              # VS Code Java debugger configuration
│   └── settings.json            # Java project configuration
│
├── bin/                         # Compiled .class files (auto-generated)
│
├── db/
│   └── db_schema.sql            # MySQL database setup script
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar  # MySQL JDBC driver
│
├── out/                         # Additional compiled output
│
├── src/
│   ├── App.java                 # Main application entry point
│   │
│   ├── LOGIN & REGISTRATION
│   ├── LoginWindow.java         # Login and registration UI
│   │
│   ├── TEACHER INTERFACE
│   ├── TeacherDashboard.java    # Teacher main interface
│   │
│   ├── STUDENT INTERFACE
│   ├── StudentPortal.java       # Student main interface
│   │
│   ├── DATABASE LAYER
│   ├── DatabaseConnection.java  # Database connection utility
│   ├── UserDAO.java             # User authentication
│   ├── StudentDAO.java          # Student management
│   ├── SubjectDAO.java          # Subject management
│   ├── AttendanceDAO.java       # Attendance records
│   │
│   └── MODELS
│       ├── User.java            # User (Teacher/Student) model
│       ├── Student.java         # Student model
│       ├── Subject.java         # Subject model
│       └── Attendance.java      # Attendance model
│
└── README.md                    # Project documentation
```

---

## ✅ Prerequisites Checklist

Before you start, ensure you have:

- [ ] Java Development Kit (JDK) 11 or higher
- [ ] MySQL Server 5.7 or higher
- [ ] Visual Studio Code
- [ ] Extension Pack for Java (in VS Code)
- [ ] MySQL JDBC Driver (included in lib/)
- [ ] JavaFX SDK (optional, if using command line)

### System Requirements
- **OS**: Windows 10/11, macOS, or Linux
- **RAM**: Minimum 2GB
- **Disk Space**: 500MB
- **MySQL Port**: 3306 (default)

---

## 🔧 Installation Steps

### Step 1: Download & Setup Project Files

1. **Download the project** to your desired location
2. **Verify folder structure**:
   ```
   StudentAttendaceManager/
   ├── .vscode/
   ├── bin/
   ├── db/
   ├── lib/
   ├── src/
   └── README.md
   ```

### Step 2: MySQL Database Setup

#### Option A: Using MySQL Command Line

1. **Open Command Prompt/Terminal** and connect to MySQL:
   ```bash
   mysql -u root -p
   ```

2. **Run the database script**:
   ```bash
   source db/db_schema.sql;
   ```

3. **Verify database creation**:
   ```sql
   SHOW DATABASES;
   USE student_attendance_db;
   SHOW TABLES;
   SELECT * FROM users;  -- Should show sample data
   ```

#### Option B: Using MySQL Workbench

1. **Open MySQL Workbench**
2. **Click File → Open SQL Script**
3. **Select** `db/db_schema.sql`
4. **Click Execute** (Ctrl+Shift+Enter)
5. **Verify** the database is created

### Step 3: Configure Database Connection

Edit `src/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/student_attendance_db";
private static final String USER = "root";      // Your MySQL username
private static final String PASSWORD = "root";  // Your MySQL password
```

**Common Issues:**
- If MySQL is on different port: `jdbc:mysql://localhost:3307/...`
- If no password: Use empty string `""`
- If username is different: Change `"root"` to your username

### Step 4: Configure JavaFX (if needed)

If running from command line, download JavaFX SDK from [javafx.io](https://javafx.io)

Add to `.vscode/settings.json`:
```json
"java.runtimeName": "JavaSE-11",
"java.jdkPath": "/path/to/jdk11"
```

### Step 5: Open in VS Code

1. **Open VS Code**
2. **File → Open Folder** → Select `StudentAttendaceManager`
3. **Wait for Java extension to load** (check bottom status bar)
4. **You should see "JAVA PROJECTS" panel** on the left

---

## ▶️ Running the Application

### Method 1: Using VS Code (Recommended)

1. **Open Run and Debug** (Ctrl+Shift+D)
2. **Select "Launch App"** from dropdown
3. **Click Play button** ▶️
4. Application will compile and launch

### Method 2: Using Command Line (Windows)

```batch
REM Navigate to project directory
cd C:\Users\YourUsername\Desktop\Sera\StudentAttendaceManager

REM Compile all Java files
javac -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java -d bin

REM Run the application
java -cp "lib\mysql-connector-j-9.5.0.jar;bin" App
```

### Method 3: Using Command Line (Mac/Linux)

```bash
# Navigate to project directory
cd ~/Desktop/Sera/StudentAttendaceManager

# Compile all Java files
javac -cp "lib/mysql-connector-j-9.5.0.jar" src/*.java -d bin

# Run the application
java -cp "lib/mysql-connector-j-9.5.0.jar:bin" App
```

---

## 🔐 Default Login Credentials

### Teacher Accounts
| Username | Password | Role |
|----------|----------|------|
| teacher1 | pass123  | Teacher |
| teacher2 | pass456  | Teacher |

### Student Accounts
| Username | Password | Role |
|----------|----------|------|
| student1 | student123 | Student |
| student2 | student123 | Student |
| student3 | student123 | Student |
| student4 | student123 | Student |
| student5 | student123 | Student |

**Security Note**: Change these credentials in production!

---

## 📖 User Guide

### For Teachers

#### 1. Dashboard Overview
- View total number of students
- See total subjects managed
- Quick access to all management features

#### 2. Manage Students
- **Add Student**: Enter name and email, click "Add Student"
- **View Students**: See all students in table format
- **Delete Student**: Click delete button next to student name

#### 3. Manage Subjects
- **Add Subject**: Enter subject name, click "Add Subject"
- **View Subjects**: See all subjects you teach
- **Delete Subject**: Click delete button next to subject

#### 4. Mark Attendance
- Select subject from dropdown
- Select student from dropdown
- Choose "Present" or "Absent"
- Click "Mark Attendance"
- Success message confirms marking

#### 5. View Reports
- Select a subject
- Table shows all students and their attendance percentages
- Automatically identifies students at risk (<75%)
- Suitable for creating weekly/monthly/yearly reports

#### 6. Smart Insights
- **Top 5 Most Regular Students**: Students with ≥90% attendance
- **Students at Risk**: Students with <75% attendance
- **Monthly Average**: Track attendance trends per subject

### For Students

#### 1. Attendance Overview
- See overall attendance percentage
- View total present and absent classes
- Quick statistics for all subjects combined

#### 2. View by Subject
- See attendance percentage for each subject
- Table format shows:
  - Subject name
  - Attendance percentage
  - Status (Safe/At Risk)
- Green for ≥75%, Red for <75%

#### 3. Alerts & Notifications
- **Red Alerts**: When attendance <75%
  - Message: "Your attendance in [Subject] is 65%. Please attend upcoming classes regularly!"
- **Green Alerts**: When attendance improves
  - Message: "Great! You improved your attendance by 10% this week!"
- **Yellow Alerts**: When attendance is borderline (70-74%)
  - Message: "Your attendance is at 70%. One more absence will put you at risk!"

#### 4. Smart Recommendations
- "You need to attend 3 more classes in English to reach 75%"
- "Your Science attendance is good, maintain consistency"
- "Excellent work in Mathematics! Keep it up!"
- Personalized advice based on performance

---

## 🗄️ Database Details

### Database: student_attendance_db

#### Tables Created:
1. **users** - Teacher and student accounts
2. **students** - Student profiles
3. **subjects** - Subjects/Courses
4. **student_subject_enrollment** - Enrollment mapping
5. **attendance** - Daily attendance records

#### Views Created (for reporting):
1. **student_attendance_summary** - Attendance percentages per student
2. **students_at_risk** - Students with <75% attendance
3. **top_regular_students** - Students with ≥90% attendance

#### Sample Data Included:
- 2 Teachers
- 5 Students
- 5 Subjects
- 15 Sample Attendance Records

---

## 🐛 Troubleshooting

### Issue: "MySQL Driver not found"
```
Error: com.mysql.cj.jdbc.Driver not found
```
**Solutions:**
- Verify `mysql-connector-j-9.5.0.jar` exists in `lib/` folder
- Check VS Code Java settings have correct classpath
- Restart VS Code

### Issue: "Connection refused: (Connection refused)"
```
Error: java.sql.SQLException: Connection refused
```
**Solutions:**
- **Check MySQL is running**:
  - Windows: Open Services and find "MySQL"
  - Mac: System Preferences → MySQL
  - Linux: `sudo service mysql status`
- **Verify port number** (usually 3306)
- **Check credentials** in DatabaseConnection.java
- **Test connection** from MySQL Workbench first

### Issue: "Access denied for user 'root'@'localhost'"
```
Error: Access denied for user 'root'@'localhost'
```
**Solutions:**
- Check password in DatabaseConnection.java
- MySQL may not have password set:
  ```java
  private static final String PASSWORD = "";  // Empty password
  ```
- Reset MySQL password if forgotten

### Issue: "No database selected" or "Unknown database"
```
Error: No database selected
```
**Solutions:**
- Run `db/db_schema.sql` script to create database
- Verify in MySQL: `SHOW DATABASES; USE student_attendance_db;`
- Check database name in connection string

### Issue: JavaFX Not Found
```
Error: javafx modules not found
```
**Solutions:**
- Install JavaFX SDK from javafx.io
- Add to VS Code settings.json with proper path
- Or add to system CLASSPATH

### Issue: "Class not found: App"
```
Error: Could not find or load main class App
```
**Solutions:**
- Ensure files are compiled: `bin/` folder contains .class files
- Rebuild project: Ctrl+Shift+B in VS Code
- Check classpath includes both .jar and bin folder

---

## 📝 Code Overview

### Key Design Patterns

**1. MVC Pattern**
- **Models**: User, Student, Subject, Attendance
- **Views**: LoginWindow, TeacherDashboard, StudentPortal
- **Controllers**: DAO classes

**2. DAO Pattern**
- UserDAO, StudentDAO, SubjectDAO, AttendanceDAO
- Separates data access from business logic
- Makes database operations reusable

**3. Singleton Pattern**
- DatabaseConnection ensures single connection management

### Class Relationships

```
User (Model)
├── UserDAO (CRUD operations)
│
User (UI)
├── LoginWindow (Entry point)
└── Routes to:
    ├── TeacherDashboard (if Teacher)
    │   ├── StudentDAO
    │   ├── SubjectDAO
    │   ├── AttendanceDAO
    │   └── Reports/Insights
    │
    └── StudentPortal (if Student)
        ├── AttendanceDAO
        ├── View Alerts
        └── Get Recommendations
```

---

## 🔄 Database Workflow

```
1. User Login
   ↓
   UserDAO.loginUser() 
   ↓
   Check credentials in 'users' table
   ↓
   Return User object

2. Teacher adds Student
   ↓
   StudentDAO.addStudent()
   ↓
   Insert into 'students' table
   ↓
   Update 'student_subject_enrollment'

3. Mark Attendance
   ↓
   AttendanceDAO.markAttendance()
   ↓
   Insert into 'attendance' table
   ↓
   Calculate percentage on-the-fly

4. View Reports
   ↓
   Query 'student_attendance_summary' view
   ↓
   Display results to teacher
```

---

## 📊 Custom SQL Queries

### Find Students at Risk
```sql
SELECT s.student_id, s.name, sub.name as subject,
       ROUND((SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) * 100.0 / 
       COUNT(a.attendance_id)), 2) as percentage
FROM students s
JOIN attendance a ON s.student_id = a.student_id
JOIN subjects sub ON a.subject_id = sub.subject_id
GROUP BY s.student_id, s.name, sub.name
HAVING percentage < 75;
```

### Find Top Performers
```sql
SELECT s.student_id, s.name, 
       ROUND(AVG(CASE WHEN a.status='Present' THEN 100 ELSE 0 END), 2) as avg_attendance
FROM students s
LEFT JOIN attendance a ON s.student_id = a.student_id
GROUP BY s.student_id, s.name
HAVING avg_attendance >= 90
ORDER BY avg_attendance DESC
LIMIT 5;
```

### Monthly Attendance Summary
```sql
SELECT s.name, sub.name,
       EXTRACT(MONTH FROM a.date) as month,
       ROUND((SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) * 100.0 / 
       COUNT(a.attendance_id)), 2) as percentage
FROM students s
JOIN attendance a ON s.student_id = a.student_id
JOIN subjects sub ON a.subject_id = sub.subject_id
WHERE EXTRACT(YEAR FROM a.date) = YEAR(CURDATE())
GROUP BY s.name, sub.name, EXTRACT(MONTH FROM a.date);
```

---

## 🚀 Next Steps

1. **Customize for your school**
   - Add your school's logo
   - Modify color scheme
   - Adjust default credentials

2. **Add more features**
   - Email notifications
   - SMS alerts
   - Parent portal
   - Analytics dashboard

3. **Deploy**
   - Create installer
   - Set up school server
   - Train staff

4. **Backup**
   - Regular MySQL backups
   - Export attendance records
   - Archive old data

---

## 📞 Support & Help

**For Java/JavaFX Issues:**
- Visit [Oracle JavaFX Documentation](https://openjfx.io/javadoc/17/)
- Check [Stack Overflow](https://stackoverflow.com/questions/tagged/javafx)

**For MySQL Issues:**
- See [MySQL Documentation](https://dev.mysql.com/doc/)
- Visit [MySQL Community Forums](https://forums.mysql.com/)

**For VS Code Issues:**
- Check [VS Code Java Documentation](https://code.visualstudio.com/docs/languages/java)
- See [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

---

## 📄 License & Credits

**Project Type**: Educational Mini Project  
**Difficulty Level**: Advanced  
**Estimated Time**: 20-30 hours  
**SDG Alignment**: SDG 4 - Quality Education  

---

## ✨ Features Implemented

- ✅ Teacher Login & Authentication
- ✅ Student Login & Authentication  
- ✅ Add/Edit/Delete Students
- ✅ Add/Edit/Delete Subjects
- ✅ Mark Attendance (Present/Absent)
- ✅ Calculate Attendance Percentages
- ✅ Generate Reports
- ✅ Smart Alerts System
- ✅ Risk Detection (<75%)
- ✅ Improvement Tracking
- ✅ Personalized Recommendations
- ✅ MySQL Database Integration
- ✅ JavaFX User Interface
- ✅ User Authentication

---

**Last Updated**: November 2024  
**Version**: 1.0.0  
**Status**: Fully Functional

Good luck with your Student Attendance Manager project! 🎓
