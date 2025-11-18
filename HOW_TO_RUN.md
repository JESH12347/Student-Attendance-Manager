# 🚀 HOW TO RUN THE APPLICATION

## Quick Answer: 3 Steps to Run

---

## **Option 1: Using VS Code (EASIEST - Recommended)**

### Step 1: Open Project in VS Code
1. Open VS Code
2. Click **File → Open Folder**
3. Select: `C:\Users\91880\Desktop\Sera\StudentAttendaceManager`
4. Wait for Java extension to load (check bottom status bar)

### Step 2: Run the Application
1. Press **Ctrl+Shift+D** (or click Run and Debug on left sidebar)
2. At the top, you should see **"Launch App"** in dropdown
3. Click the **▶️ Play button**
4. Application will compile and launch

### Step 3: Login
- **Teacher**: Username: `teacher1`, Password: `pass123`
- **Student**: Username: `student1`, Password: `student123`

---

## **Option 2: Using Command Line (Windows)**

### Step 1: Open Command Prompt
```powershell
# Navigate to project
cd C:\Users\91880\Desktop\Sera\StudentAttendaceManager
```

### Step 2: Compile
```powershell
javac -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java -d bin
```

### Step 3: Run
```powershell
java -cp "lib\mysql-connector-j-9.5.0.jar;bin" App
```

---

## **Option 3: Using Command Line (Mac/Linux)**

### Step 1: Open Terminal
```bash
cd ~/Desktop/Sera/StudentAttendaceManager
```

### Step 2: Compile
```bash
javac -cp "lib/mysql-connector-j-9.5.0.jar" src/*.java -d bin
```

### Step 3: Run
```bash
java -cp "lib/mysql-connector-j-9.5.0.jar:bin" App
```

---

## ⚠️ **BEFORE YOU RUN - Setup Required!**

### You MUST do these first:

#### 1️⃣ Setup MySQL Database
```bash
# Open MySQL Command Prompt
mysql -u root -p

# Then run this:
source db/db_schema.sql;
```

**Or use MySQL Workbench:**
- File → Open SQL Script
- Select: `db/db_schema.sql`
- Click Execute

#### 2️⃣ Configure Database Credentials
Edit: `src/DatabaseConnection.java`

**Find these lines:**
```java
private static final String USER = "root";
private static final String PASSWORD = "root";
```

**Change to match your MySQL:**
- If your MySQL username is different, change `"root"`
- If your MySQL has no password, change to `""`
- If MySQL is on different port, change `3306` to your port

#### 3️⃣ Ensure MySQL is Running
- **Windows**: Open Services and find MySQL
- **Mac**: System Preferences → MySQL
- **Linux**: `sudo service mysql status`

---

## ✅ **VERIFICATION CHECKLIST**

Before running, verify:

- [ ] MySQL Server is running
- [ ] Database created: `student_attendance_db`
- [ ] All tables exist (5 tables created)
- [ ] Credentials in `DatabaseConnection.java` are correct
- [ ] Java 11+ is installed: `java -version`
- [ ] All `.java` files are in `src/` folder
- [ ] `mysql-connector-j-9.5.0.jar` is in `lib/` folder

---

## 🐛 **TROUBLESHOOTING**

| Problem | Solution |
|---------|----------|
| "MySQL Driver not found" | Ensure JAR is in `lib/` folder and classpath includes it |
| "Connection refused" | Check MySQL is running and credentials are correct |
| "Unknown database" | Run `db_schema.sql` script first |
| "Cannot compile" | Check Java 11+ is installed |
| "Class not found: App" | Ensure all files compiled to `bin/` folder |
| App crashes immediately | Check MySQL credentials in `DatabaseConnection.java` |

---

## 🎯 **QUICKEST METHOD**

### **Just Want to Run It NOW?**

1. **Setup database** (one-time):
   ```bash
   mysql -u root -p < db/db_schema.sql
   ```

2. **Edit credentials** (one-time):
   - Open `src/DatabaseConnection.java`
   - Change `"root"` and password if needed

3. **Run in VS Code**:
   - Press `Ctrl+Shift+D`
   - Click ▶️ "Launch App"

**Done! Application runs in ~30 seconds.**

---

## 📖 **DEFAULT LOGIN CREDENTIALS**

### Teachers
```
Username: teacher1
Password: pass123

Username: teacher2
Password: pass456
```

### Students
```
Username: student1 to student5
Password: student123 (all use same)
```

---

## 🎓 **WHAT YOU'LL SEE**

1. **Login Screen** → Enter credentials
2. **Teacher Dashboard** (if teacher) or **Student Portal** (if student)
3. Start using the application!

---

## 📚 **NEED MORE HELP?**

- **Full Setup**: Read `SETUP_GUIDE.md`
- **Quick Start**: Read `QUICK_START.md`
- **All Features**: Read `FEATURES.md`
- **Where to Start**: Read `START_HERE.md`

---

## ✨ **YOU'RE READY!**

Follow one of the three methods above and your Student Attendance Manager will be running! 🎉

**Recommended: Use Option 1 (VS Code) - it's the easiest!**
