# Architecture & Design Documentation

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│          Loan Approval System Architecture                  │
└─────────────────────────────────────────────────────────────┘

┌──────────────────────┐
│   Swing GUI Layer    │
├──────────────────────┤
│ - LoanApprovalApp    │
│ - DashboardPanel     │
│ - CustomerMgmtPanel  │
│ - LoanAppPanel       │
│ - HistoryPanel       │
└──────────┬───────────┘
           │ Uses
           ▼
┌──────────────────────┐
│  Business Logic      │
├──────────────────────┤
│ - LoanApprovalEngine │
│ - ApprovalCriteria   │
└──────────┬───────────┘
           │ Uses
           ▼
┌──────────────────────┐
│  Data Access Layer   │
├──────────────────────┤
│ - DatabaseHandler    │
└──────────┬───────────┘
           │ Uses
           ▼
┌──────────────────────┐
│   SQLite Database    │
├──────────────────────┤
│ - customers          │
│ - loanrequests       │
│ - approvalresults    │
└──────────────────────┘

┌──────────────────────┐
│   Data Models        │
├──────────────────────┤
│ - Customer           │
│ - LoanRequest        │
│ - ApprovalResult     │
│ - ApprovalCriteria   │
└──────────────────────┘
```

## Class Responsibilities

### Data Model Classes

#### Customer.java
- Represents a loan applicant
- Properties: income, creditScore, liabilities, employment details
- Getters/Setters for all properties

#### LoanRequest.java
- Represents a loan application request
- Properties: loanAmount, loanTermMonths, loanType, purpose
- Linked to Customer via customerId

#### ApprovalResult.java
- Represents the outcome of loan evaluation
- Properties: approved status, amount, interestRate, reason, score
- Linked to LoanRequest via loanId

#### ApprovalCriteria.java
- Defines evaluation thresholds
- Properties: minimumIncome, creditScoreLevels, debtRatios, employmentRules
- Configurable during runtime

### Business Logic Classes

#### LoanApprovalEngine.java
```
evaluateLoan(Customer, LoanRequest) -> ApprovalResult
├── checkIncome()          [+25 points]
├── checkCreditScore()     [+10-30 points]
├── checkDebtToIncome()    [+0-20 points]
├── checkEmployment()      [+5-15 points]
├── checkLoanAmount()      [+10 points]
└── calculateInterestRate()
```

Approval Score Calculation:
- Total Points: 0-100
- ≥50: APPROVED
- 40-50: CONDITIONAL (75% of amount)
- <40: REJECTED

### Database Layer

#### DatabaseHandler.java
Methods:
```
// Customer Operations
- addCustomer(Customer)
- getCustomerById(int)
- getAllCustomers()
- updateCustomer(Customer)
- deleteCustomer(int)

// Loan Request Operations
- addLoanRequest(LoanRequest)
- getLoanRequestById(int)
- getLoanRequestsByCustomerId(int)
- getAllLoanRequests()

// Approval Results
- addApprovalResult(ApprovalResult)
- getApprovalResultByLoanId(int)
- getAllApprovalResults()
- getApprovalResultsByStatus(String)
```

### GUI Layer

#### LoanApprovalApplication.java
Main window container with:
- JTabbedPane for navigation
- Menu bar (File, Tools, Help)
- Panel management
- Refresh functionality

#### DashboardPanel.java
Statistics display:
- Total customers count
- Total loan applications
- Approved vs Rejected loans
- Average approval score
- Average interest rate

#### CustomerManagementPanel.java
CRUD operations:
- Form to add/edit customers
- Table display of all customers
- Delete functionality
- Data validation

#### LoanApplicationPanel.java
Loan evaluation workflow:
- Customer selection
- Loan details input
- Real-time evaluation
- Result display with detailed breakdown

#### ApprovalHistoryPanel.java
Historical tracking:
- Table of all approvals
- Filter by status
- Detailed result view
- CSV export capability

## Design Patterns Used

### 1. **Model-View-Controller (MVC)**
- Models: Customer, LoanRequest, ApprovalResult
- Views: GUI Panels
- Controllers: LoanApprovalEngine, DatabaseHandler

### 2. **Data Access Object (DAO)**
- DatabaseHandler acts as DAO
- Abstracts database operations
- Centralizes SQL queries

### 3. **Factory Pattern**
- DatabaseHandler creates database connections
- ApprovalResult creation from evaluation

### 4. **Observer Pattern**
- JComboBox and JTable listeners for data changes
- Panel refresh mechanisms

### 5. **Strategy Pattern**
- Different approval strategies based on customer profile
- Interest rate calculation strategies

## Database Design

### Normalization
- All tables follow 3NF (Third Normal Form)
- Primary keys for each table
- Foreign keys establish relationships
- No data redundancy

### Relationships
```
customers (1) ──── (Many) loanrequests
                        │
                        └──── (1 to 1) approvalresults
```

### Indexes (Recommended)
```sql
CREATE INDEX idx_customer_id ON loanrequests(customerId);
CREATE INDEX idx_loan_id ON approvalresults(loanId);
CREATE INDEX idx_approval_status ON approvalresults(status);
```

## Error Handling

### Exception Management
- NumberFormatException for invalid inputs
- SQLException for database errors
- NullPointerException prevention with null checks
- User-friendly error dialogs

### Input Validation
- Income validation (positive number)
- Credit score range (300-850)
- Loan amount within criteria
- Employment years (0-60)

## Performance Considerations

### Query Optimization
- Single database queries instead of loops
- ResultSet iteration minimized
- Proper use of SQL WHERE clauses
- Index usage on foreign keys

### Memory Management
- Lazy loading of large result sets
- Connection pooling (future enhancement)
- Resource cleanup in finally blocks
- Garbage collection optimization

## Security Measures

### Current Implementation
- SQL injection prevention via PreparedStatement
- Input validation and sanitization
- Access control (basic role-based in future)

### Future Enhancements
- User authentication
- Password hashing
- Audit logging
- Data encryption

## Extensibility Points

### Easy to Extend:
1. **New Approval Criteria**: Add fields to ApprovalCriteria
2. **New Loan Types**: Add to ComboBox and LoanType enum
3. **Custom Reports**: Create new panels extending JPanel
4. **Integration**: Modify DatabaseHandler for different DBs
5. **UI Customization**: Add themes and styling

## Testing Considerations

### Unit Testing
- Test each evaluation rule independently
- Mock database calls
- Validate calculation logic

### Integration Testing
- End-to-end loan approval workflow
- Database CRUD operations
- GUI component interactions

### System Testing
- Multiple concurrent applications
- Large dataset handling
- Long-term stability

## Configuration & Customization

### Runtime Configuration
- ApprovalCriteria can be modified via GUI
- Settings persist in database (future)
- Different rule sets per loan type (future)

### Code Configuration
- Default values in ApprovalCriteria constructor
- Easy to adjust thresholds
- Modular design for different strategies

## Maintenance Guidelines

### Adding New Features:
1. Create new class following naming convention
2. Update relevant data model if needed
3. Add methods to DatabaseHandler
4. Create new GUI component if needed
5. Update main application to integrate

### Code Quality:
- Follow Java naming conventions
- Use meaningful variable names
- Add JavaDoc comments
- Maintain consistent indentation
- Keep methods small and focused

### Documentation:
- Update README.md for user changes
- Update ARCHITECTURE.md for structure changes
- Add inline comments for complex logic
- Maintain CHANGELOG for version history
