import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DatabaseHandler class manages all database operations
 * Uses SQLite for storing customer, loan requests, and approval results
 */
public class DatabaseHandler {
    private static final String DB_URL = "jdbc:sqlite:data/loanapproval.db";
    private Connection connection;

    public DatabaseHandler() {
        initializeDatabase();
    }

    /**
     * Initializes the database and creates tables if they don't exist
     */
    private void initializeDatabase() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            createTables();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates necessary tables in the database
     */
    private void createTables() {
        String[] createTableQueries = {
            "CREATE TABLE IF NOT EXISTS customers (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "firstName TEXT NOT NULL, " +
            "lastName TEXT NOT NULL, " +
            "email TEXT, " +
            "phone TEXT, " +
            "annualIncome REAL NOT NULL, " +
            "creditScore INTEGER NOT NULL, " +
            "existingLiabilities REAL NOT NULL, " +
            "employmentStatus TEXT NOT NULL, " +
            "yearsOfEmployment INTEGER NOT NULL, " +
            "createdDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP)",

            "CREATE TABLE IF NOT EXISTS loanrequests (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "customerId INTEGER NOT NULL, " +
            "loanAmount REAL NOT NULL, " +
            "loanTermMonths INTEGER NOT NULL, " +
            "loanType TEXT NOT NULL, " +
            "purpose TEXT, " +
            "requestDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
            "FOREIGN KEY(customerId) REFERENCES customers(id))",

            "CREATE TABLE IF NOT EXISTS approvalresults (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "loanId INTEGER NOT NULL, " +
            "approved INTEGER NOT NULL, " +
            "status TEXT NOT NULL, " +
            "approvalAmount REAL NOT NULL, " +
            "interestRate REAL NOT NULL, " +
            "reason TEXT, " +
            "approvalScore INTEGER NOT NULL, " +
            "processingDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
            "FOREIGN KEY(loanId) REFERENCES loanrequests(id))"
        };

        try (Statement stmt = connection.createStatement()) {
            for (String query : createTableQueries) {
                stmt.execute(query);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============== CUSTOMER OPERATIONS ==============

    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (firstName, lastName, email, phone, annualIncome, creditScore, " +
                    "existingLiabilities, employmentStatus, yearsOfEmployment) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPhone());
            pstmt.setDouble(5, customer.getAnnualIncome());
            pstmt.setInt(6, customer.getCreditScore());
            pstmt.setDouble(7, customer.getExistingLiabilities());
            pstmt.setString(8, customer.getEmploymentStatus());
            pstmt.setInt(9, customer.getYearsOfEmployment());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Customer(
                    rs.getInt("id"),
                    rs.getString("firstName"),
                    rs.getString("lastName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDouble("annualIncome"),
                    rs.getInt("creditScore"),
                    rs.getDouble("existingLiabilities"),
                    rs.getString("employmentStatus"),
                    rs.getInt("yearsOfEmployment")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers ORDER BY id DESC";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                customers.add(new Customer(
                    rs.getInt("id"),
                    rs.getString("firstName"),
                    rs.getString("lastName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDouble("annualIncome"),
                    rs.getInt("creditScore"),
                    rs.getDouble("existingLiabilities"),
                    rs.getString("employmentStatus"),
                    rs.getInt("yearsOfEmployment")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }

    public void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET firstName=?, lastName=?, email=?, phone=?, annualIncome=?, " +
                    "creditScore=?, existingLiabilities=?, employmentStatus=?, yearsOfEmployment=? WHERE id=?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPhone());
            pstmt.setDouble(5, customer.getAnnualIncome());
            pstmt.setInt(6, customer.getCreditScore());
            pstmt.setDouble(7, customer.getExistingLiabilities());
            pstmt.setString(8, customer.getEmploymentStatus());
            pstmt.setInt(9, customer.getYearsOfEmployment());
            pstmt.setInt(10, customer.getCustomerId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCustomer(int id) {
        String sql = "DELETE FROM customers WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ============== LOAN REQUEST OPERATIONS ==============

    public int addLoanRequest(LoanRequest loanRequest) {
        String sql = "INSERT INTO loanrequests (customerId, loanAmount, loanTermMonths, loanType, purpose) " +
                    "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, loanRequest.getCustomerId());
            pstmt.setDouble(2, loanRequest.getLoanAmount());
            pstmt.setInt(3, loanRequest.getLoanTermMonths());
            pstmt.setString(4, loanRequest.getLoanType());
            pstmt.setString(5, loanRequest.getPurpose());
            pstmt.executeUpdate();
            
            ResultSet generatedKeys = pstmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public LoanRequest getLoanRequestById(int id) {
        String sql = "SELECT * FROM loanrequests WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new LoanRequest(
                    rs.getInt("id"),
                    rs.getInt("customerId"),
                    rs.getDouble("loanAmount"),
                    rs.getInt("loanTermMonths"),
                    rs.getString("loanType"),
                    rs.getString("purpose"),
                    rs.getLong("requestDate")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<LoanRequest> getLoanRequestsByCustomerId(int customerId) {
        List<LoanRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM loanrequests WHERE customerId = ? ORDER BY id DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                requests.add(new LoanRequest(
                    rs.getInt("id"),
                    rs.getInt("customerId"),
                    rs.getDouble("loanAmount"),
                    rs.getInt("loanTermMonths"),
                    rs.getString("loanType"),
                    rs.getString("purpose"),
                    rs.getLong("requestDate")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    public List<LoanRequest> getAllLoanRequests() {
        List<LoanRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM loanrequests ORDER BY id DESC";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                requests.add(new LoanRequest(
                    rs.getInt("id"),
                    rs.getInt("customerId"),
                    rs.getDouble("loanAmount"),
                    rs.getInt("loanTermMonths"),
                    rs.getString("loanType"),
                    rs.getString("purpose"),
                    rs.getLong("requestDate")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    // ============== APPROVAL RESULT OPERATIONS ==============

    public void addApprovalResult(ApprovalResult result) {
        String sql = "INSERT INTO approvalresults (loanId, approved, status, approvalAmount, interestRate, reason, approvalScore) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, result.getLoanId());
            pstmt.setInt(2, result.isApproved() ? 1 : 0);
            pstmt.setString(3, result.getStatus());
            pstmt.setDouble(4, result.getApprovalAmount());
            pstmt.setDouble(5, result.getInterestRate());
            pstmt.setString(6, result.getReason());
            pstmt.setInt(7, result.getApprovalScore());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ApprovalResult getApprovalResultByLoanId(int loanId) {
        String sql = "SELECT * FROM approvalresults WHERE loanId = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, loanId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new ApprovalResult(
                    rs.getInt("loanId"),
                    rs.getInt("approved") == 1,
                    rs.getString("status"),
                    rs.getDouble("approvalAmount"),
                    rs.getDouble("interestRate"),
                    rs.getString("reason"),
                    rs.getInt("approvalScore")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<ApprovalResult> getAllApprovalResults() {
        List<ApprovalResult> results = new ArrayList<>();
        String sql = "SELECT * FROM approvalresults ORDER BY id DESC";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                results.add(new ApprovalResult(
                    rs.getInt("loanId"),
                    rs.getInt("approved") == 1,
                    rs.getString("status"),
                    rs.getDouble("approvalAmount"),
                    rs.getDouble("interestRate"),
                    rs.getString("reason"),
                    rs.getInt("approvalScore")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public List<ApprovalResult> getApprovalResultsByStatus(String status) {
        List<ApprovalResult> results = new ArrayList<>();
        String sql = "SELECT * FROM approvalresults WHERE status = ? ORDER BY id DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new ApprovalResult(
                    rs.getInt("loanId"),
                    rs.getInt("approved") == 1,
                    rs.getString("status"),
                    rs.getDouble("approvalAmount"),
                    rs.getDouble("interestRate"),
                    rs.getString("reason"),
                    rs.getInt("approvalScore")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
