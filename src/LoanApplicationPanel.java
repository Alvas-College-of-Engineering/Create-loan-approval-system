import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * LoanApplicationPanel - Allows customers to apply for loans
 */
public class LoanApplicationPanel extends JPanel {
    private DatabaseHandler dbHandler;
    private LoanApprovalEngine approvalEngine;
    private JComboBox<String> customerCombo;
    private JTextField loanAmountField, loanTermField;
    private JComboBox<String> loanTypeCombo, purposeCombo;
    private JTextArea resultArea;

    public LoanApplicationPanel(DatabaseHandler dbHandler, LoanApprovalEngine approvalEngine) {
        this.dbHandler = dbHandler;
        this.approvalEngine = approvalEngine;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Top Panel - Loan Application Form
        add(createFormPanel(), BorderLayout.NORTH);

        // Center Panel - Results
        add(createResultsPanel(), BorderLayout.CENTER);

        // Bottom Panel - Buttons
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Loan Application Form"));

        // Customer Selection
        formPanel.add(new JLabel("Select Customer:"));
        customerCombo = new JComboBox<>();
        customerCombo.addActionListener(e -> updateCustomerCombo());
        formPanel.add(customerCombo);

        // Loan Type
        formPanel.add(new JLabel("Loan Type:"));
        loanTypeCombo = new JComboBox<>(new String[]{
            "Personal Loan", "Home Loan", "Auto Loan", "Education Loan", "Business Loan"
        });
        formPanel.add(loanTypeCombo);

        // Loan Amount
        formPanel.add(new JLabel("Loan Amount ($):"));
        loanAmountField = new JTextField(15);
        formPanel.add(loanAmountField);

        // Loan Term
        formPanel.add(new JLabel("Loan Term (Months):"));
        loanTermField = new JTextField(15);
        formPanel.add(loanTermField);

        // Purpose
        formPanel.add(new JLabel("Purpose:"));
        purposeCombo = new JComboBox<>(new String[]{
            "Home Purchase", "Debt Consolidation", "Home Improvement", "Car Purchase", "Education", "Business Expansion", "Personal Use"
        });
        formPanel.add(purposeCombo);

        return formPanel;
    }

    private JPanel createResultsPanel() {
        JPanel resultsPanel = new JPanel(new BorderLayout());
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Approval Result"));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        resultsPanel.add(scrollPane, BorderLayout.CENTER);

        return resultsPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton submitButton = new JButton("Submit Application");
        submitButton.setFont(new Font("Arial", Font.BOLD, 12));
        submitButton.addActionListener(e -> submitLoanApplication());

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearForm());

        JButton refreshButton = new JButton("Refresh Customers");
        refreshButton.addActionListener(e -> updateCustomerCombo());

        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        return buttonPanel;
    }

    private void updateCustomerCombo() {
        customerCombo.removeAllItems();
        List<Customer> customers = dbHandler.getAllCustomers();

        for (Customer customer : customers) {
            customerCombo.addItem(customer.getCustomerId() + " - " + customer.getFullName());
        }

        if (customerCombo.getItemCount() == 0) {
            customerCombo.addItem("No customers available");
        }
    }

    private void submitLoanApplication() {
        try {
            if (customerCombo.getItemCount() == 0 || customerCombo.getSelectedItem().toString().equals("No customers available")) {
                JOptionPane.showMessageDialog(this, "Please add a customer first!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Parse customer ID
            String selectedItem = customerCombo.getSelectedItem().toString();
            int customerId = Integer.parseInt(selectedItem.split(" - ")[0]);

            // Get customer
            Customer customer = dbHandler.getCustomerById(customerId);
            if (customer == null) {
                JOptionPane.showMessageDialog(this, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Parse loan details
            double loanAmount = Double.parseDouble(loanAmountField.getText());
            int loanTerm = Integer.parseInt(loanTermField.getText());
            String loanType = (String) loanTypeCombo.getSelectedItem();
            String purpose = (String) purposeCombo.getSelectedItem();

            // Create loan request
            LoanRequest loanRequest = new LoanRequest(
                0,
                customerId,
                loanAmount,
                loanTerm,
                loanType,
                purpose,
                System.currentTimeMillis()
            );

            // Save loan request to database
            int loanId = dbHandler.addLoanRequest(loanRequest);
            loanRequest.setLoanId(loanId);

            // Evaluate loan
            ApprovalResult result = approvalEngine.evaluateLoan(customer, loanRequest);
            result.setLoanId(loanId);

            // Save approval result to database
            dbHandler.addApprovalResult(result);

            // Display result
            displayResult(customer, loanRequest, result);

            // Clear form
            clearForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayResult(Customer customer, LoanRequest loanRequest, ApprovalResult result) {
        StringBuilder resultText = new StringBuilder();
        resultText.append("================================\n");
        resultText.append("    LOAN APPROVAL RESULT\n");
        resultText.append("================================\n\n");

        resultText.append("APPLICATION DETAILS:\n");
        resultText.append("-------------------\n");
        resultText.append("Loan ID: ").append(result.getLoanId()).append("\n");
        resultText.append("Customer: ").append(customer.getFullName()).append("\n");
        resultText.append("Email: ").append(customer.getEmail()).append("\n");
        resultText.append("Phone: ").append(customer.getPhone()).append("\n\n");

        resultText.append("LOAN INFORMATION:\n");
        resultText.append("----------------\n");
        resultText.append("Loan Type: ").append(loanRequest.getLoanType()).append("\n");
        resultText.append("Requested Amount: $").append(String.format("%.2f", loanRequest.getLoanAmount())).append("\n");
        resultText.append("Loan Term: ").append(loanRequest.getLoanTermMonths()).append(" months\n");
        resultText.append("Purpose: ").append(loanRequest.getPurpose()).append("\n\n");

        resultText.append("APPLICANT PROFILE:\n");
        resultText.append("-----------------\n");
        resultText.append("Annual Income: $").append(String.format("%.2f", customer.getAnnualIncome())).append("\n");
        resultText.append("Credit Score: ").append(customer.getCreditScore()).append("\n");
        resultText.append("Existing Liabilities: $").append(String.format("%.2f", customer.getExistingLiabilities())).append("\n");
        double dti = customer.getExistingLiabilities() / customer.getAnnualIncome();
        resultText.append("Debt-to-Income Ratio: ").append(String.format("%.2f%%", dti * 100)).append("\n");
        resultText.append("Employment Status: ").append(customer.getEmploymentStatus()).append("\n");
        resultText.append("Years of Employment: ").append(customer.getYearsOfEmployment()).append("\n\n");

        resultText.append("DECISION:\n");
        resultText.append("--------\n");
        resultText.append("Status: ").append(result.getStatus()).append("\n");
        resultText.append("Approval Score: ").append(result.getApprovalScore()).append("/100\n");
        resultText.append("Approved Amount: $").append(String.format("%.2f", result.getApprovalAmount())).append("\n");
        resultText.append("Interest Rate: ").append(String.format("%.2f%%", result.getInterestRate())).append("\n");
        resultText.append("Reason: ").append(result.getReason()).append("\n\n");

        if (result.isApproved()) {
            resultText.append("✓ APPLICATION APPROVED\n");
        } else {
            resultText.append("✗ APPLICATION REJECTED\n");
        }

        resultText.append("================================\n");
        resultText.append("Generated: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        resultText.append("================================\n");

        resultArea.setText(resultText.toString());
    }

    private void clearForm() {
        loanAmountField.setText("");
        loanTermField.setText("");
        loanTypeCombo.setSelectedIndex(0);
        purposeCombo.setSelectedIndex(0);
        resultArea.setText("");
    }

    public void refreshData() {
        updateCustomerCombo();
    }
}
