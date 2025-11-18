# Student Attendance Manager

A JavaFX-based desktop application for managing student attendance with MySQL database integration. This project maps to SDG 4 – Quality Education.

## Features

### Teacher Interface
- **Teacher Login**: Secure login via username/password with access to all student records
- **Manage Students**: Add, edit, and delete student profiles; assign subjects
- **Mark Attendance**: Daily attendance marking for each subject (Present/Absent dropdown)
- **View Reports**: Generate weekly, monthly, yearly reports with subject-wise and overall attendance percentages
- **Smart Insights**:
  - Top 5 Most Regular Students
  - Students at Risk (<75% attendance)
  - Monthly Average Attendance per Subject
  - Trend analysis showing attendance improvement

### Student Interface
- **Student Login**: Access attendance for all enrolled subjects
- **View Attendance**: Daily, weekly, monthly attendance with bar graphs per subject
- **Alert System**: 
  - Red alerts for attendance <75%
  - Green motivational messages for improvements
  - Suggestions to reach 75% threshold
- **Smart Recommendations**: Personalized suggestions based on attendance patterns

## Project Structure

```
StudentAttendaceManager/
├── .vscode/
│   ├── launch.json          # VS Code launch configuration
│   └── settings.json        # VS Code settings for Java
├── bin/                     # Compiled .class files
├── db/
│   └── db_schema.sql        # MySQL database setup script
├── lib/
│   └── mysql-connector-j-9.5.0.jar  # MySQL JDBC driver
├── out/                     # Additional output directory
├── src/
│   ├── App.java             # Main application entry point
│   ├── LoginWindow.java     # Login & Registration UI
│   ├── TeacherDashboard.java # Teacher interface
│   ├── StudentPortal.java   # Student interface
│   ├── DatabaseConnection.java  # Database utility
│   ├── UserDAO.java         # User database operations
│   ├── StudentDAO.java      # Student database operations
│   ├── SubjectDAO.java      # Subject database operations
│   ├── AttendanceDAO.java   # Attendance database operations
│   ├── User.java            # User model
│   ├── Student.java         # Student model
│   ├── Subject.java         # Subject model
│   └── Attendance.java      # Attendance model
└── README.md
```

## Prerequisites

1. **Java Development Kit (JDK)**: JDK 11 or higher
2. **JavaFX SDK**: JavaFX 17 or higher
3. **MySQL Server**: MySQL 5.7 or higher
4. **MySQL Connector/J**: JDBC driver (included in lib folder)

## Installation & Setup

### Step 1: Database Setup

1. Open MySQL Workbench or MySQL Command Line Client
2. Run the SQL script to create the database:
   ```bash
   mysql -u root -p < db/db_schema.sql
   ```
3. Enter your MySQL password when prompted
4. The script will create:
   - Database: `student_attendance_db`
   - Tables: users, students, subjects, attendance, student_subject_enrollment
   - Sample data for testing

### Step 2: Database Connection Configuration

Edit `DatabaseConnection.java` with your MySQL credentials:
```java
private static final String URL = "jdbc:mysql://localhost:3306/student_attendance_db";
private static final String USER = "root";      // Your MySQL username
private static final String PASSWORD = "root";  // Your MySQL password
```

### Step 3: Compile and Run

#### Using VS Code:

1. Install Extension Pack for Java (if not already installed)
2. Open the project folder in VS Code
3. Press `Ctrl+Shift+D` to open Run and Debug
4. Click "Launch App" to run the application

#### Using Command Line:

```bash
# Compile all Java files
javac -cp "lib/mysql-connector-j-9.5.0.jar" src/*.java -d bin

# Run the application
java -cp "lib/mysql-connector-j-9.5.0.jar;bin" App
```

## Default Login Credentials

### Teachers:
- Username: `teacher1` | Password: `pass123`
- Username: `teacher2` | Password: `pass456`

### Students:
- Username: `student1` | Password: `student123`
- Username: `student2` | Password: `student123`
- Username: `student3` | Password: `student123`

## Key Classes

### Model Classes
- **User.java**: Represents teachers and students
- **Student.java**: Student profile information
- **Subject.java**: Subject/Course information
- **Attendance.java**: Attendance records

### DAO Classes (Data Access Object)
- **UserDAO.java**: Handle user authentication and retrieval
- **StudentDAO.java**: CRUD operations for students
- **SubjectDAO.java**: CRUD operations for subjects
- **AttendanceDAO.java**: Attendance marking and reporting

### UI Classes
- **App.java**: Application entry point
- **LoginWindow.java**: Login and registration interface
- **TeacherDashboard.java**: Teacher management interface
- **StudentPortal.java**: Student view and alerts interface

### Utility Classes
- **DatabaseConnection.java**: MySQL connection management

## Database Schema

### users Table
```sql
- user_id (PK): Unique user identifier
- username (UNIQUE): Login username
- password: User password
- role: 'teacher' or 'student'
- email: User email
- created_at: Account creation timestamp
```

### students Table
```sql
- student_id (PK): Unique student identifier
- name: Student name
- email: Student email
- teacher_id (FK): Assigned teacher
- user_id (FK): Associated user account
```

### subjects Table
```sql
- subject_id (PK): Unique subject identifier
- name: Subject name
- teacher_id (FK): Teacher who teaches this subject
```

### attendance Table
```sql
- attendance_id (PK): Unique attendance record
- student_id (FK): Student identifier
- subject_id (FK): Subject identifier
- date: Attendance date
- status: 'Present' or 'Absent'
- marked_at: When attendance was marked
```

## Useful SQL Queries

### Get Attendance Percentage for a Student in a Subject
```sql
SELECT 
    s.name,
    sub.name as subject,
    COUNT(a.attendance_id) as total_classes,
    SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) as present_classes,
    ROUND((SUM(CASE WHEN a.status='Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(a.attendance_id)), 2) as attendance_percentage
FROM students s
JOIN attendance a ON s.student_id = a.student_id
JOIN subjects sub ON a.subject_id = sub.subject_id
WHERE s.student_id = 1 AND sub.subject_id = 1
GROUP BY s.name, sub.name;
```

### View Students at Risk (< 75%)
```sql
SELECT * FROM students_at_risk;
```

### View Top Regular Students (>= 90%)
```sql
SELECT * FROM top_regular_students;
```

## How to Use

### For Teachers:

1. **Login**: Enter credentials and select "Teacher" role
2. **Manage Students**: Add new students and assign them to subjects
3. **Mark Attendance**: 
   - Select a subject
   - Select a student
   - Mark as Present or Absent
   - Click "Mark Attendance"
4. **View Reports**: 
   - Select a subject to see all students' attendance percentages
   - Identify students at risk automatically
5. **Smart Insights**: View statistics about top performers and at-risk students

### For Students:

1. **Login**: Enter credentials and select "Student" role
2. **View Attendance**: See attendance records for each subject
3. **Check Alerts**: 
   - Red alerts if attendance < 75%
   - Green messages for improvements
4. **Get Recommendations**: 
   - See how many classes needed to reach 75%
   - Get personalized suggestions for improvement

## Technology Stack

- **Frontend**: JavaFX 17+
- **Backend**: Java 11+
- **Database**: MySQL 5.7+
- **Database Driver**: MySQL Connector/J 9.5.0
- **IDE**: Visual Studio Code with Extension Pack for Java

## Troubleshooting

### Issue: "MySQL Driver not found"
**Solution**: Ensure `mysql-connector-j-9.5.0.jar` is in the `lib` folder and configured in classpath.

### Issue: "Connection refused"
**Solution**: 
- Verify MySQL server is running
- Check database credentials in `DatabaseConnection.java`
- Ensure database is created by running `db_schema.sql`

### Issue: JavaFX not found
**Solution**:
- Download JavaFX SDK from javafx.io
- Add to .vscode/settings.json with proper path

## Future Enhancements

1. Email notifications for students at risk
2. SMS alerts system
3. Parent login portal
4. Advanced analytics and data visualization
5. Mobile app for attendance viewing
6. Biometric attendance marking
7. Automated email reports
8. Integration with school management system

## License

This project is created for educational purposes as part of SDG 4 - Quality Education initiative.

## Support

For issues or questions, contact the development team or refer to the MySQL documentation and JavaFX tutorials.

---

**Project Name**: Student Attendance Manager  
**Version**: 1.0  
**Created**: November 2024  
**SDG Mapping**: SDG 4 – Quality Education
