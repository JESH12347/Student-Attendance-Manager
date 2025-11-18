# ⚡ SUPER QUICK START - 10 MINUTES

## 🎯 You Have 3 Things to Do

---

## **STEP 1: Setup Database (5 minutes)**

### Option A: Using MySQL Command Line
```bash
# Open Command Prompt/PowerShell
mysql -u root -p

# Type your MySQL password: 123456

# Paste this:
source db/db_schema.sql;

# Should show: Query OK messages
```

### Option B: Using MySQL Workbench
1. Open MySQL Workbench
2. File → Open SQL Script
3. Select: `db/db_schema.sql`
4. Click Execute (Lightning icon)
5. Done!

---

## **STEP 2: Check Credentials (1 minute)**

Open: `src/DatabaseConnection.java`

```java
private static final String USER = "root";           // ✓ Looks good
private static final String PASSWORD = "123456";    // ✓ Matches MySQL
```

**If your MySQL password is different, change "123456" to your password**

---

## **STEP 3: Run Application (3 minutes)**

### Using VS Code (EASIEST):
```
1. Open project in VS Code
2. Press Ctrl+Shift+D
3. Click ▶️ Play button for "Launch App"
4. Wait for application to start
```

### Using Command Line:
```powershell
# Navigate to folder
cd C:\Users\91880\Desktop\Sera\StudentAttendaceManager

# Compile
javac -cp "lib\mysql-connector-j-9.5.0.jar" src\*.java -d bin

# Run
java -cp "lib\mysql-connector-j-9.5.0.jar;bin" App
```

---

## **STEP 4: Login (30 seconds)**

**Teacher Account:**
- Username: `teacher1`
- Password: `pass123`

**Student Account:**
- Username: `student1`
- Password: `student123`

---

## ✅ **That's It! You're Done!**

The application is now running! 🎉

---

## 🆘 **If Something Goes Wrong**

| Error | Fix |
|-------|-----|
| MySQL connection error | Make sure MySQL is running |
| Database doesn't exist | Run `db_schema.sql` script |
| Login fails | Check credentials in `DatabaseConnection.java` |
| Won't compile | Check Java 11+ is installed |

---

## 📖 **For More Details**

- **Full Setup**: Read `SETUP_GUIDE.md`
- **How to Use**: Read `FEATURES.md`
- **Troubleshooting**: Read `README.md`
- **Where to Start**: Read `START_HERE.md`

---

**That's all! Enjoy your Student Attendance Manager!** 🎓
