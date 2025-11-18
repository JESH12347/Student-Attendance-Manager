# 🚀 Quick Start Guide

## 5-Minute Setup

### 1️⃣ Database Setup (2 minutes)
```bash
# Windows Command Prompt
mysql -u root -p < db\db_schema.sql

# Mac/Linux Terminal
mysql -u root -p < db/db_schema.sql
```
When prompted, enter your MySQL password.

### 2️⃣ Configure MySQL Credentials (1 minute)
Edit `src/DatabaseConnection.java`:
```java
private static final String USER = "root";      // Your username
private static final String PASSWORD = "root";  // Your password
```

### 3️⃣ Run Application (1 minute)
**Option A - VS Code:**
1. Open project in VS Code
2. Press Ctrl+Shift+D
3. Click ▶️ "Launch App"

**Option B - Command Line (Windows):**
```batch
javac -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java -d bin
java -cp "lib\mysql-connector-j-9.5.0.jar;bin" App
```

### 4️⃣ Login
**Teacher:** teacher1 / pass123  
**Student:** student1 / student123

---

## 📁 Project Files Checklist

```
✓ .vscode/launch.json         - Debug config
✓ .vscode/settings.json       - Java config
✓ src/App.java               - Main class
✓ src/LoginWindow.java       - Login UI
✓ src/TeacherDashboard.java  - Teacher interface
✓ src/StudentPortal.java     - Student interface
✓ src/DatabaseConnection.java - DB utility
✓ src/*DAO.java              - Database operations
✓ src/*.java                 - Model classes
✓ lib/mysql-connector.jar    - MySQL driver
✓ db/db_schema.sql           - Database script
✓ README.md                  - Documentation
✓ SETUP_GUIDE.md             - Detailed guide
```

---

## 🆘 Common Issues

| Issue | Solution |
|-------|----------|
| "MySQL Driver not found" | Ensure `mysql-connector-j-9.5.0.jar` in lib/ folder |
| "Connection refused" | Check MySQL is running on port 3306 |
| "Access denied" | Verify username/password in DatabaseConnection.java |
| "Unknown database" | Run `db/db_schema.sql` script |
| App crashes on startup | Check Java 11+ is installed |

---

## 🎓 Sample Data

### Teachers (Login as Teacher)
- Username: teacher1, Password: pass123
- Username: teacher2, Password: pass456

### Students (Login as Student)
- Username: student1-5, Password: student123

### Subjects Available
- Mathematics
- Science
- English
- History
- Geography

---

## 📊 What's in the Database

- **2 Teachers** with their own students and subjects
- **5 Students** enrolled in various subjects
- **5 Subjects** assigned to teachers
- **15+ Attendance Records** for testing reports

---

## 💡 Quick Features

| Feature | Where |
|---------|-------|
| Add Students | Teacher → Manage Students |
| Mark Attendance | Teacher → Mark Attendance |
| View Reports | Teacher → View Reports |
| Smart Insights | Teacher → Smart Insights |
| Check Attendance | Student → Attendance Overview |
| View Alerts | Student → Alerts & Notifications |
| Get Recommendations | Student → Recommendations |

---

## ⚙️ Customization

### Change Database Credentials
File: `src/DatabaseConnection.java`
```java
private static final String URL = "jdbc:mysql://localhost:3306/student_attendance_db";
private static final String USER = "YOUR_USERNAME";
private static final String PASSWORD = "YOUR_PASSWORD";
```

### Change Default Subjects
File: `db/db_schema.sql`
Line: ~100 (INSERT INTO subjects...)

### Change UI Colors
File: `src/TeacherDashboard.java` or `src/StudentPortal.java`
Search for `-fx-background-color:` and modify hex colors

---

## 📞 Need Help?

1. Check SETUP_GUIDE.md for detailed instructions
2. Review README.md for full documentation
3. Check database is created: `SHOW TABLES;` in MySQL
4. Ensure all .java files compile without errors
5. Verify MySQL Connector JAR is in classpath

---

## ✅ Verification Checklist

Before reporting issues:
- [ ] MySQL server is running
- [ ] Database is created: `USE student_attendance_db;`
- [ ] All tables exist: `SHOW TABLES;`
- [ ] Credentials in DatabaseConnection.java match your MySQL setup
- [ ] All Java files are in src/ folder
- [ ] mysql-connector.jar is in lib/ folder
- [ ] Java 11+ is installed: `java -version`
- [ ] VS Code has Extension Pack for Java installed

---

**You're all set! Enjoy managing attendance digitally! 🎉**

For full documentation, see README.md and SETUP_GUIDE.md
