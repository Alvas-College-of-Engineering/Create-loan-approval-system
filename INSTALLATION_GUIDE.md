# Loan Approval System - Installation & Setup Guide

## Prerequisites Installation

### Step 1: Install Java Development Kit (JDK)

The system requires Java 8 or higher (JDK, not just JRE).

#### Windows Installation:

1. Download JDK from: https://www.oracle.com/java/technologies/downloads/
   - Select Windows x64 Installer
   - Or use OpenJDK: https://adoptopenjdk.net/

2. Run the installer and follow the installation wizard

3. Set JAVA_HOME environment variable:
   - Press `Win + X` and select "System"
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Click "New" under System variables
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-XX` (where XX is your version)
   - Click OK

4. Add Java to PATH:
   - In Environment Variables, edit "Path"
   - Add: `%JAVA_HOME%\bin`
   - Click OK

5. Verify installation in Command Prompt:
   ```
   javac -version
   java -version
   ```

#### macOS Installation:

```bash
# Using Homebrew
brew install openjdk@17

# Or download from Oracle/OpenJDK websites
```

#### Linux Installation:

```bash
# Ubuntu/Debian
sudo apt-get install default-jdk

# Fedora/RHEL
sudo yum install java-17-openjdk-devel
```

### Step 2: Download SQLite JDBC Driver

The system automatically downloads it during compilation, but you can manually download:

1. Visit: https://github.com/xerial/sqlite-jdbc/releases
2. Download: `sqlite-jdbc-3.41.2.1.jar`
3. Place in: `lib/` folder

## Compilation Steps

### Option 1: Automated Compilation (Recommended)

#### Windows:
```bash
cd C:\Users\[YourUsername]\OneDrive\Desktop\Java_Project
compile.bat
```

#### macOS/Linux:
```bash
cd ~/Desktop/Java_Project
bash compile.sh
```

### Option 2: Manual Compilation

```bash
# Navigate to project directory
cd Java_Project

# Create bin directory
mkdir bin

# Download JDBC driver (if not already present)
# Place sqlite-jdbc.jar in lib/ folder

# Compile all files
javac -cp "lib/*" -d bin src/*.java

# On Windows, use semicolon instead of colon:
javac -cp "lib\*" -d bin src\*.java
```

## Running the Application

### After Successful Compilation:

#### Windows:
```bash
run.bat
```

#### macOS/Linux:
```bash
bash run.sh
```

#### Manual Execution:
```bash
# Windows
java -cp "lib\*;bin" LoanApprovalApplication

# macOS/Linux
java -cp "lib/*:bin" LoanApprovalApplication
```

## Troubleshooting

### Error: "javac is not recognized"
- **Solution**: Java is not installed or not in PATH
- Check: `javac -version` in Command Prompt
- Install JDK from: https://www.oracle.com/java/technologies/downloads/

### Error: "sqlite-jdbc.jar not found"
- **Solution**: Download manually from https://github.com/xerial/sqlite-jdbc/releases
- Place in `lib/` folder
- Ensure filename is exactly: `sqlite-jdbc.jar`

### Error: "Cannot find symbol"
- **Solution**: Ensure all .java files are in `src/` folder
- Recompile with: `javac -cp "lib/*" -d bin src/*.java`

### Application Won't Start
- **Solution**: Check database folder exists: `mkdir data`
- Ensure compiled classes are in `bin/` folder
- Verify JDBC driver is in `lib/` folder

### Permission Denied (Linux/macOS)
- **Solution**: Make scripts executable
  ```bash
  chmod +x compile.sh
  chmod +x run.sh
  ```

## Verifying Installation

### Check Java Installation:
```bash
java -version
javac -version
```

### Check Project Structure:
```
Java_Project/
├── bin/                    (created after compilation)
│   └── *.class            (compiled bytecode)
├── data/                   (database folder)
├── lib/
│   └── sqlite-jdbc.jar
├── src/
│   └── *.java
├── compile.bat/sh
├── run.bat/sh
└── README.md
```

### Test Compilation:
```bash
cd Java_Project
javac -version  # Should show Java compiler version
compile.bat     # Or compile.sh on Linux/macOS
```

## System Requirements

| Component | Requirement |
|-----------|-------------|
| Java | 8 or higher |
| Memory | 512 MB minimum |
| Disk Space | 50 MB minimum |
| OS | Windows, macOS, Linux |
| GUI | Swing (included with Java) |
| Database | SQLite 3 (via JDBC) |

## Quick Start Summary

```bash
# 1. Install Java (one-time)
# Download and install from oracle.com

# 2. Navigate to project
cd Java_Project

# 3. Compile
compile.bat  # Windows
bash compile.sh  # macOS/Linux

# 4. Run
run.bat      # Windows
bash run.sh  # macOS/Linux
```

## Additional Resources

- Java Documentation: https://docs.oracle.com/javase/
- SQLite JDBC: https://github.com/xerial/sqlite-jdbc
- Swing Documentation: https://docs.oracle.com/javase/tutorial/uiswing/

## Getting Help

If you encounter issues:
1. Check that Java 8+ is installed: `java -version`
2. Verify all source files are present in `src/` folder
3. Ensure `lib/` folder contains `sqlite-jdbc.jar`
4. Check file permissions on Linux/macOS
5. Review error messages carefully

## IDE Support (Optional)

You can also open this project in IDEs like:
- **IntelliJ IDEA**: File > Open > Select project folder
- **Eclipse**: File > Import > Existing Projects into Workspace
- **NetBeans**: File > Open Project
- **VS Code**: Install Extension Pack for Java

The project will automatically recognize the structure and compile correctly.
