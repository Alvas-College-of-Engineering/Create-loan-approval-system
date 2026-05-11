# API Documentation & Developer Guide

## Quick Reference

### Model Classes API

#### Customer Class
```java
// Constructor
Customer(int id, String firstName, String lastName, String email, String phone,
         double annualIncome, int creditScore, double existingLiabilities,
         String employmentStatus, int yearsOfEmployment)

// Key Methods
String getFullName()                    // Returns "FirstName LastName"
double getAnnualIncome()
int getCreditScore()
double getExistingLiabilities()
String getEmploymentStatus()
int getYearsOfEmployment()
```

#### LoanRequest Class
```java
// Constructor
LoanRequest(int loanId, int customerId, double loanAmount, 
           int loanTermMonths, String loanType, String purpose, long requestDate)

// Key Methods
int getLoanId()
int getCustomerId()
double getLoanAmount()
int getLoanTermMonths()
String getLoanType()
String getPurpose()
```

#### ApprovalResult Class
```java
// Constructor
ApprovalResult(int loanId, boolean approved, String status, 
              double approvalAmount, double interestRate, 
              String reason, int approvalScore)

// Key Methods
boolean isApproved()
String getStatus()                      // "APPROVED", "REJECTED", "CONDITIONAL"
double getApprovalAmount()
double getInterestRate()
String getReason()
int getApprovalScore()                  // 0-100
```

#### ApprovalCriteria Class
```java
// Default Constructor (sets standard criteria)
ApprovalCriteria()

// Configuration Methods
double getMinimumAnnualIncome()         // Default: 25000
int getMinimumCreditScore()             // Default: 600
double getMaximumDebtToIncomeRatio()   // Default: 0.43
int getMinimumYearsOfEmployment()       // Default: 2
double getMaximumLoanAmount()           // Default: 500000

// Validation
boolean isEmploymentStatusAcceptable(String status)
```

### Business Logic API

#### LoanApprovalEngine Class
```java
// Constructor
LoanApprovalEngine()
LoanApprovalEngine(ApprovalCriteria criteria)

// Main Evaluation Method
ApprovalResult evaluateLoan(Customer customer, LoanRequest loanRequest)
/*
 * Evaluates loan application and returns ApprovalResult
 * 
 * Evaluation Steps:
 * 1. Income verification (≥ minimum income)
 * 2. Credit score assessment (≥ minimum score)
 * 3. Debt-to-income ratio check (≤ maximum ratio)
 * 4. Employment status verification
 * 5. Loan amount validation
 * 6. Loan term validation
 * 7. Loan-to-income ratio check
 * 
 * Returns: ApprovalResult with:
 * - approved: true/false
 * - status: "APPROVED", "REJECTED", or "CONDITIONAL"
 * - approvalAmount: actual approved amount
 * - interestRate: calculated rate
 * - reason: explanation of decision
 * - approvalScore: 0-100 score
 */

// Configuration
ApprovalCriteria getCriteria()
void setCriteria(ApprovalCriteria criteria)
```

### Database API

#### DatabaseHandler Class

**Customer Operations:**
```java
void addCustomer(Customer customer)
/*
 * Adds new customer to database
 * Parameters: Customer object with all fields populated
 * Returns: void (database auto-increments ID)
 * Throws: SQLException if database error
 */

Customer getCustomerById(int id)
/*
 * Retrieves specific customer
 * Parameters: Customer ID (primary key)
 * Returns: Customer object or null if not found
 */

List<Customer> getAllCustomers()
/*
 * Retrieves all customers
 * Returns: List of all Customer objects
 * Note: Returns empty list if no customers exist
 */

void updateCustomer(Customer customer)
/*
 * Updates existing customer record
 * Parameters: Customer object with ID and updated fields
 * Returns: void
 */

void deleteCustomer(int id)
/*
 * Deletes customer and related loan records
 * Parameters: Customer ID to delete
 * Returns: void
 * Warning: Cascading delete applies
 */
```

**Loan Request Operations:**
```java
int addLoanRequest(LoanRequest loanRequest)
/*
 * Adds new loan request to database
 * Returns: Auto-generated loan ID
 */

LoanRequest getLoanRequestById(int id)
/*
 * Retrieves specific loan request
 * Returns: LoanRequest object or null if not found
 */

List<LoanRequest> getLoanRequestsByCustomerId(int customerId)
/*
 * Retrieves all loans for specific customer
 * Returns: List of LoanRequest objects
 */

List<LoanRequest> getAllLoanRequests()
/*
 * Retrieves all loan requests
 * Returns: List of all LoanRequest objects
 */
```

**Approval Results Operations:**
```java
void addApprovalResult(ApprovalResult result)
/*
 * Stores loan approval decision
 * Parameters: ApprovalResult with evaluation details
 */

ApprovalResult getApprovalResultByLoanId(int loanId)
/*
 * Retrieves approval decision for specific loan
 * Returns: ApprovalResult object or null if not found
 */

List<ApprovalResult> getAllApprovalResults()
/*
 * Retrieves all approval decisions
 * Returns: List of all ApprovalResult objects
 */

List<ApprovalResult> getApprovalResultsByStatus(String status)
/*
 * Filters approval results by status
 * Parameters: status = "APPROVED", "REJECTED", or "CONDITIONAL"
 * Returns: Filtered list of ApprovalResult objects
 */
```

**Connection Management:**
```java
void closeConnection()
/*
 * Closes database connection
 * Call when application terminates
 */
```

## Usage Examples

### Example 1: Create and Evaluate a Loan Application
```java
// Create database handler
DatabaseHandler dbHandler = new DatabaseHandler();
LoanApprovalEngine engine = new LoanApprovalEngine();

// Create customer
Customer customer = new Customer(0, "John", "Doe", "john@email.com", 
                                 "555-1234", 75000, 720, 15000, 
                                 "Employed", 5);
dbHandler.addCustomer(customer);

// Retrieve customer (get the ID from database)
Customer savedCustomer = dbHandler.getAllCustomers().get(0);

// Create loan request
LoanRequest request = new LoanRequest(0, savedCustomer.getCustomerId(), 
                                     50000, 60, "Personal Loan", 
                                     "Home Improvement", 
                                     System.currentTimeMillis());
int loanId = dbHandler.addLoanRequest(request);

// Evaluate loan
ApprovalResult result = engine.evaluateLoan(savedCustomer, request);
result.setLoanId(loanId);
dbHandler.addApprovalResult(result);

// Display result
System.out.println("Status: " + result.getStatus());
System.out.println("Approved: " + result.isApproved());
System.out.println("Score: " + result.getApprovalScore());

dbHandler.closeConnection();
```

### Example 2: Customize Approval Criteria
```java
LoanApprovalEngine engine = new LoanApprovalEngine();
ApprovalCriteria criteria = engine.getCriteria();

// Adjust criteria
criteria.setMinimumAnnualIncome(50000);      // Increase from 25000
criteria.setMinimumCreditScore(650);         // Increase from 600
criteria.setMaximumDebtToIncomeRatio(0.50);  // Increase from 0.43
criteria.setMaximumLoanAmount(750000);       // Increase from 500000

engine.setCriteria(criteria);
```

### Example 3: Query Approval History
```java
DatabaseHandler dbHandler = new DatabaseHandler();

// Get all approved loans
List<ApprovalResult> approved = dbHandler.getApprovalResultsByStatus("APPROVED");
for (ApprovalResult result : approved) {
    LoanRequest request = dbHandler.getLoanRequestById(result.getLoanId());
    System.out.println("Loan " + result.getLoanId() + ": $" + 
                      request.getLoanAmount() + " at " + 
                      result.getInterestRate() + "%");
}

// Get specific customer's loans
int customerId = 5;
List<LoanRequest> customerLoans = 
    dbHandler.getLoanRequestsByCustomerId(customerId);
for (LoanRequest loan : customerLoans) {
    ApprovalResult decision = 
        dbHandler.getApprovalResultByLoanId(loan.getLoanId());
    System.out.println("Decision: " + decision.getStatus());
}
```

## Approval Score Breakdown

### Points Distribution (out of 100)

| Factor | Points | Condition |
|--------|--------|-----------|
| **Income** | 25 | ≥ Minimum Income |
| **Credit Score** | 30 | ≥ Excellent (750+) |
| | 25 | Good (700-749) |
| | 15 | Fair (650-699) |
| | 10 | Poor (600-649) |
| **Debt-to-Income** | 20 | < 20% |
| | 15 | 20-35% |
| **Employment** | 15 | Employed + min years |
| | 5 | Employed < min years |
| **Loan Validation** | 10 | Within amount range |

### Decision Matrix

| Score Range | Status | Action |
|------------|--------|--------|
| ≥ 50 | APPROVED | Approve full amount |
| 40-49 | CONDITIONAL | Approve 75% of amount |
| < 40 | REJECTED | Deny application |

## Interest Rate Formula

```
Base Rate = 5.0%

Credit Score Adjustment:
- Excellent (≥750): -1.5%
- Good (700-749): -0.75%
- Fair (650-699): +0.5%
- Poor (<650): +1.5%

Final Rate = Max(3.0%, Base Rate + Adjustment)
Minimum floor: 3.0%
```

## Error Codes & Messages

### Database Errors
- SQLException: Database connection or query failure
- NullPointerException: Customer/Loan not found

### Validation Errors
- NumberFormatException: Invalid numeric input
- Invalid email/phone format (future validation)

### Business Logic Errors
- Insufficient income: "Annual income is below minimum requirement"
- Low credit score: "Credit score is below minimum requirement"
- High debt ratio: "Debt-to-income ratio is too high"
- Unacceptable status: "Employment status is not acceptable"
- Invalid loan amount: "Loan amount is outside acceptable range"

## SQL Queries (Reference)

### Key Queries Used

```sql
-- Insert Customer
INSERT INTO customers (firstName, lastName, email, phone, annualIncome, 
creditScore, existingLiabilities, employmentStatus, yearsOfEmployment) 
VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)

-- Get Customer by ID
SELECT * FROM customers WHERE id = ?

-- Get All Customers
SELECT * FROM customers ORDER BY id DESC

-- Insert Loan Request
INSERT INTO loanrequests (customerId, loanAmount, loanTermMonths, 
loanType, purpose) VALUES (?, ?, ?, ?, ?)

-- Get Loans by Status
SELECT * FROM approvalresults WHERE status = ? ORDER BY id DESC

-- Join Query (future use)
SELECT c.*, lr.*, ar.* FROM customers c
JOIN loanrequests lr ON c.id = lr.customerId
JOIN approvalresults ar ON lr.id = ar.loanId
WHERE c.id = ?
```

## Thread Safety

Current implementation is **NOT thread-safe** for concurrent operations:
- DatabaseHandler shares single connection
- No synchronization on data access
- GUI operations run on EDT (Event Dispatch Thread)

### Future Enhancement:
```java
// Connection pooling for concurrent access
HikariConfig config = new HikariConfig();
config.setJdbcUrl(DB_URL);
config.setMaximumPoolSize(10);
```

## Performance Optimization Tips

1. **Add Indexes:**
```sql
CREATE INDEX idx_customer_email ON customers(email);
CREATE INDEX idx_loan_status ON approvalresults(status);
```

2. **Batch Operations:**
```java
// Load multiple customers efficiently
List<Customer> customers = dbHandler.getAllCustomers();
// Use streaming
customers.stream()
    .filter(c -> c.getCreditScore() > 700)
    .forEach(System.out::println);
```

3. **Cache Results:**
```java
private Map<Integer, Customer> customerCache = new HashMap<>();
public Customer getCustomer(int id) {
    return customerCache.computeIfAbsent(id, k -> 
        dbHandler.getCustomerById(k));
}
```

## Contributing Guidelines

When extending the system:
1. Follow existing naming conventions
2. Add JavaDoc comments for public methods
3. Update this documentation
4. Test with sample data
5. Maintain backward compatibility
6. Keep methods focused and small
