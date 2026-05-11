# QUICK START GUIDE

## 5-Minute Setup

### Step 1: Install Java (One-Time)
1. Download Java from: https://www.oracle.com/java/technologies/downloads/
2. Install it (keep default path)
3. Restart your computer

### Step 2: Verify Java Installation
Open Command Prompt/Terminal and type:
```bash
java -version
javac -version
```

You should see version output. If not, Java isn't installed correctly.

### Step 3A: Run the Browser Web App
Navigate to the project folder and run:

**Windows:**
```bash
build-web.bat
run-web.bat
```

**Mac/Linux:**
```bash
bash build-web.sh
bash run-web.sh
```

Then open:

```text
http://localhost:8080
```

### Step 3B: Compile the Desktop App
Navigate to the project folder and run:

**Windows:**
```bash
compile.bat
```

**Mac/Linux:**
```bash
bash compile.sh
```

Wait for "Compilation Successful!" message.

### Step 4: Run the Desktop App
**Windows:**
```bash
run.bat
```

**Mac/Linux:**
```bash
bash run.sh
```

The Loan Approval System window will open!

---

## Basic Usage (5 Minutes)

### Adding a Customer

1. Click the **"Customers"** tab
2. Fill in the form:
   - First Name: John
   - Last Name: Smith
   - Email: john@email.com
   - Phone: 555-1234
   - Annual Income: 85000
   - Credit Score: 750
   - Existing Liabilities: 15000
   - Employment Status: Employed
   - Years of Employment: 5

3. Click **"Add Customer"**
4. Customer appears in the table below

### Applying for a Loan

1. Click the **"Apply for Loan"** tab
2. Select customer from dropdown
3. Choose Loan Type (e.g., "Personal Loan")
4. Enter Loan Amount: 50000
5. Enter Loan Term: 60 (months)
6. Choose Purpose
7. Click **"Submit Application"**
8. See the approval result!

### Viewing Results

1. Click the **"Approval History"** tab
2. View all loan approvals
3. Click on any row to see details
4. Use Status filter to view only approved/rejected/conditional

### Dashboard

1. Click the **"Dashboard"** tab
2. View statistics:
   - Total customers
   - Total applications
   - Approved vs Rejected
   - Average scores

---

## What You'll See

### Approval Example 1: ✅ APPROVED
```
Status: APPROVED
Approved Amount: $50,000
Interest Rate: 4.5%
Reason: Application meets all criteria
```

### Approval Example 2: ❌ REJECTED
```
Status: REJECTED
Approved Amount: $0
Interest Rate: N/A
Reason: Credit score is below minimum requirement
```

### Approval Example 3: ⚠️ CONDITIONAL
```
Status: CONDITIONAL
Approved Amount: $37,500 (75% of requested)
Interest Rate: 6.0%
Reason: Application is borderline
```

---

## Approval Criteria (What Gets Evaluated)

✓ **Income Check**
- Minimum required: $25,000/year

✓ **Credit Score**
- Minimum: 600
- Excellent: 750+
- Good: 700-749
- Fair: 650-699
- Poor: 600-649

✓ **Debt-to-Income Ratio**
- Maximum allowed: 43%
- Calculated as: Existing Liabilities ÷ Annual Income

✓ **Employment**
- Must be: Employed, Self-Employed, or Retired
- Minimum: 2 years employment

✓ **Loan Amount**
- Minimum: $1,000
- Maximum: $500,000

✓ **Loan Term**
- Minimum: 12 months
- Maximum: 360 months (30 years)

---

## Interest Rate Calculation

Interest rates are automatically calculated based on credit score:

| Credit Score | Adjustment | Example Rate |
|------------|-----------|----------------|
| 750+ (Excellent) | -1.5% | 3.5% |
| 700-749 (Good) | -0.75% | 4.25% |
| 650-699 (Fair) | +0.5% | 5.5% |
| 600-649 (Poor) | +1.5% | 6.5% |

Base Rate: 5.0% | Minimum: 3.0%

---

## Sample Test Data

To quickly populate the database with test customers:

**Windows:**
```bash
javac -cp "lib\*" -d bin src\SampleDataLoader.java
java -cp "lib\*;bin" SampleDataLoader
```

**Mac/Linux:**
```bash
javac -cp "lib/*" -d bin src/SampleDataLoader.java
java -cp "lib/*:bin" SampleDataLoader
```

This adds 8 sample customers to test the system.

---

## Common Issues & Solutions

### "javac is not recognized"
→ Java is not installed or not in your PATH
→ Solution: Install Java and restart your computer

### "sqlite-jdbc.jar not found"
→ The compilation script couldn't download the JDBC driver
→ Solution: Run compile.bat/sh again with internet connection

### Nothing happens when I click "Submit Application"
→ No customers have been added yet
→ Solution: Add a customer first in the Customers tab

### Application crashes after running
→ Database folder doesn't exist
→ Solution: Create a "data" folder in the project directory

### Compilation takes a long time
→ First compilation downloads JDBC driver
→ Solution: Wait for it to complete (usually 1-2 minutes)

---

## Menu Options

### File Menu
- **Exit** - Close the application

### Tools Menu
- **Refresh Data** - Reload all data from database
- **Settings** - Customize approval criteria

### Help Menu
- **About** - View application information

---

## Tips & Tricks

💡 **View Approvals Quick**
- Go to Approval History tab
- Use Status filter dropdown to see only APPROVED or REJECTED

💡 **Test Different Scenarios**
- Add multiple customers with different credit scores
- Try requesting different loan amounts
- See how scores and interest rates change

💡 **Export Data**
- Go to Approval History tab
- Click "Export to CSV"
- Opens CSV file with all approval records

💡 **Customize Rules**
- Go to Tools → Settings
- Change minimum income, credit score, etc.
- Click Save
- New rules apply immediately to future applications

---

## File Organization

After running for the first time:
```
Java_Project/
├── bin/                  ← Compiled Java code
├── data/
│   └── loanapproval.db  ← Database file (created)
├── lib/
│   └── sqlite-jdbc.jar  ← Database driver
└── src/                 ← Source code files
```

---

## Learn More

For more detailed information:
- **README.md** - Full documentation
- **INSTALLATION_GUIDE.md** - Setup instructions
- **ARCHITECTURE.md** - System design
- **API_DOCUMENTATION.md** - Developer reference

---

## Need Help?

1. Check that Java is installed: `java -version`
2. Ensure database folder exists: Check for `data/` folder
3. Try recompiling: `compile.bat` or `bash compile.sh`
4. Restart the application
5. Review README.md for more information

---

**You're ready to go! Start by adding a customer and submitting a loan application.** 🚀
