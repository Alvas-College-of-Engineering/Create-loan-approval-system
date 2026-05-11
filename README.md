# Loan Approval System

A comprehensive Java-based Loan Approval System with both a Swing desktop app and a Spring Boot dynamic web app that runs in the browser.

## Browser Web App

The browser version lives in `web/` and exposes REST APIs plus a static HTML/CSS/JavaScript frontend.

### Build the Web App

**Windows:**
```bash
build-web.bat
```

**Linux/Mac:**
```bash
bash build-web.sh
```

The build scripts use system Maven when available. On this machine, a project-local Maven copy is available under `.tools/apache-maven-3.9.9`.

### Run in the Browser

**Windows:**
```bash
run-web.bat
```

**Linux/Mac:**
```bash
bash run-web.sh
```

Then open:

```text
http://localhost:8080
```

## Features

- **Customer Management**: Add, edit, delete, and view customer profiles
- **Dynamic Loan Evaluation**: Intelligent loan approval engine with customizable criteria
- **Spring Boot Web Interface**: Browser-based dashboard, customer management, loan application, and approval history
- **Swing GUI Interface**: User-friendly desktop application with multiple functional panels
- **Approval History**: Track and filter loan approvals with detailed analysis
- **Dashboard Analytics**: View real-time statistics and metrics
- **SQLite Database**: Persistent data storage with dynamic retrieval
- **Interest Rate Calculation**: Automatic rate calculation based on credit score and approval score
- **CSV Export**: Export approval history to CSV format

## Project Structure

```
Java_Project/
├── src/
│   ├── Customer.java              # Customer model class
│   ├── LoanRequest.java            # Loan request model class
│   ├── ApprovalResult.java         # Approval result model class
│   ├── ApprovalCriteria.java       # Criteria configuration class
│   ├── LoanApprovalEngine.java     # Core business logic
│   ├── DatabaseHandler.java        # Database operations
│   ├── LoanApprovalApplication.java # Main application window
│   ├── DashboardPanel.java         # Dashboard panel
│   ├── CustomerManagementPanel.java # Customer management UI
│   ├── LoanApplicationPanel.java   # Loan application UI
│   └── ApprovalHistoryPanel.java   # Approval history UI
├── lib/                            # External libraries
├── data/                           # Database files
└── compile.bat / compile.sh        # Compilation script
```

## System Requirements

- Java 8 or higher
- SQLite JDBC driver (automatically included in compilation)

## Compilation Instructions

### On Windows:
1. Navigate to the project folder
2. Run: `compile.bat`

### On Linux/Mac:
1. Navigate to the project folder
2. Run: `bash compile.sh`

### Manual Compilation:
```bash
# Download SQLite JDBC driver
# Place it in lib/ folder

# Compile all Java files
javac -cp "lib/*" -d bin src/*.java

# Run the application
java -cp "lib/*:bin" LoanApprovalApplication
```

## Running the Application

### After successful compilation:

**Windows:**
```bash
run.bat
```

**Linux/Mac:**
```bash
bash run.sh
```

**Manual:**
```bash
java -cp "lib/*:bin" LoanApprovalApplication
```

## Usage Guide

### 1. Customer Management
- Add new customers with financial details
- Edit existing customer information
- Delete customers (cascading to related loans)
- View all registered customers

### 2. Loan Application
- Select a customer from the dropdown
- Choose loan type and purpose
- Enter loan amount and term
- System automatically evaluates and displays approval decision

### 3. Approval Criteria
- Income-based evaluation
- Credit score assessment
- Debt-to-income ratio calculation
- Employment status verification
- Loan amount validation

### 4. Interest Rate Calculation
- Excellent Credit (≥750): -1.5% adjustment
- Good Credit (700-749): -0.75% adjustment
- Fair Credit (650-699): +0.5% adjustment
- Poor Credit (<650): +1.5% adjustment

### 5. Dashboard
- View total customers and loan applications
- Monitor approved vs rejected loans
- Check average approval scores
- Track average interest rates

### 6. Approval History
- View all loan approvals
- Filter by status (Approved, Rejected, Conditional)
- View detailed approval information
- Export data to CSV

## Database Schema

### customers table
- id (PRIMARY KEY)
- firstName, lastName
- email, phone
- annualIncome, creditScore
- existingLiabilities
- employmentStatus, yearsOfEmployment
- createdDate

### loanrequests table
- id (PRIMARY KEY)
- customerId (FOREIGN KEY)
- loanAmount, loanTermMonths
- loanType, purpose
- requestDate

### approvalresults table
- id (PRIMARY KEY)
- loanId (FOREIGN KEY)
- approved, status
- approvalAmount, interestRate
- reason, approvalScore
- processingDate

## Approval Logic

1. **Income Check**: Minimum annual income requirement
2. **Credit Score Check**: Minimum credit score threshold
3. **Debt-to-Income Ratio**: Maximum DTI ratio validation
4. **Employment Verification**: Employment status and history check
5. **Loan Amount Validation**: Amount within acceptable range
6. **Loan Term Validation**: Term within 12-360 months
7. **Loan-to-Income Ratio**: Maximum 3.0x annual income

## Approval Scores

The system assigns approval scores (0-100) based on:
- Income: +25 points
- Credit Score: +10-30 points
- Debt-to-Income: +0-20 points
- Employment: +5-15 points
- Loan Amount: +10 points

**Score Interpretation:**
- ≥50: Approved
- 40-50: Conditional approval (75% of requested amount)
- <40: Rejected

## Customization

Access Settings menu to customize:
- Minimum annual income
- Minimum credit score
- Maximum debt-to-income ratio
- Minimum years of employment
- Maximum loan amount

## Troubleshooting

### Database Connection Issues
- Ensure `data/` folder exists
- Check SQLite JDBC driver is in `lib/` folder
- Verify file permissions

### Compilation Errors
- Ensure Java Development Kit (JDK) is installed
- Add JDBC driver to classpath
- Check all source files are in `src/` folder

### Runtime Issues
- Check database connection
- Verify customer exists before applying for loan
- Ensure valid numeric input in forms

## License

This project is developed for educational purposes.

## Author

Developed as a comprehensive Loan Approval System application.

## Version

1.0 - Initial Release (May 2026)
