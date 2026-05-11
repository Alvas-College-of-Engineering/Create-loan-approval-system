import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * CustomerManagementPanel - Manages customer information
 */
public class CustomerManagementPanel extends JPanel {
    private DatabaseHandler dbHandler;
    private JTable customerTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, emailField, phoneField;
    private JTextField incomeField, creditScoreField, liabilitiesField;
    private JComboBox<String> employmentCombo;
    private JSpinner yearsSpinner;

    public CustomerManagementPanel(DatabaseHandler dbHandler) {
        this.dbHandler = dbHandler;
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Top Panel - Add/Edit Customer
        add(createFormPanel(), BorderLayout.NORTH);

        // Middle Panel - Customer Table
        add(createTablePanel(), BorderLayout.CENTER);

        // Bottom Panel - Buttons
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));

        // First Name
        formPanel.add(new JLabel("First Name:"));
        firstNameField = new JTextField(15);
        formPanel.add(firstNameField);

        // Last Name
        formPanel.add(new JLabel("Last Name:"));
        lastNameField = new JTextField(15);
        formPanel.add(lastNameField);

        // Email
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField(15);
        formPanel.add(emailField);

        // Phone
        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField(15);
        formPanel.add(phoneField);

        // Annual Income
        formPanel.add(new JLabel("Annual Income:"));
        incomeField = new JTextField(15);
        formPanel.add(incomeField);

        // Credit Score
        formPanel.add(new JLabel("Credit Score:"));
        creditScoreField = new JTextField(15);
        formPanel.add(creditScoreField);

        // Existing Liabilities
        formPanel.add(new JLabel("Existing Liabilities:"));
        liabilitiesField = new JTextField(15);
        formPanel.add(liabilitiesField);

        // Employment Status
        formPanel.add(new JLabel("Employment Status:"));
        employmentCombo = new JComboBox<>(new String[]{"Employed", "Self-Employed", "Retired", "Unemployed"});
        formPanel.add(employmentCombo);

        // Years of Employment
        formPanel.add(new JLabel("Years of Employment:"));
        yearsSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 60, 1));
        formPanel.add(yearsSpinner);

        return formPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Customer List"));

        String[] columns = {"ID", "Name", "Email", "Phone", "Annual Income", "Credit Score", "Liabilities", "Employment", "Years Emp"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        customerTable.setRowHeight(25);
        customerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && customerTable.getSelectedRow() != -1) {
                loadCustomerData();
            }
        });

        JScrollPane scrollPane = new JScrollPane(customerTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addButton = new JButton("Add Customer");
        addButton.addActionListener(e -> addCustomer());

        JButton updateButton = new JButton("Update Customer");
        updateButton.addActionListener(e -> updateCustomer());

        JButton deleteButton = new JButton("Delete Customer");
        deleteButton.addActionListener(e -> deleteCustomer());

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshData());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        return buttonPanel;
    }

    private void loadCustomerData() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow != -1) {
            int customerId = (int) tableModel.getValueAt(selectedRow, 0);
            Customer customer = dbHandler.getCustomerById(customerId);

            if (customer != null) {
                firstNameField.setText(customer.getFirstName());
                lastNameField.setText(customer.getLastName());
                emailField.setText(customer.getEmail());
                phoneField.setText(customer.getPhone());
                incomeField.setText(String.valueOf(customer.getAnnualIncome()));
                creditScoreField.setText(String.valueOf(customer.getCreditScore()));
                liabilitiesField.setText(String.valueOf(customer.getExistingLiabilities()));
                employmentCombo.setSelectedItem(customer.getEmploymentStatus());
                yearsSpinner.setValue(customer.getYearsOfEmployment());
            }
        }
    }

    private void addCustomer() {
        try {
            Customer customer = new Customer(
                0,
                firstNameField.getText(),
                lastNameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                Double.parseDouble(incomeField.getText()),
                Integer.parseInt(creditScoreField.getText()),
                Double.parseDouble(liabilitiesField.getText()),
                (String) employmentCombo.getSelectedItem(),
                (int) yearsSpinner.getValue()
            );

            dbHandler.addCustomer(customer);
            JOptionPane.showMessageDialog(this, "Customer added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            refreshData();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to update!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int customerId = (int) tableModel.getValueAt(selectedRow, 0);
            Customer customer = new Customer(
                customerId,
                firstNameField.getText(),
                lastNameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                Double.parseDouble(incomeField.getText()),
                Integer.parseInt(creditScoreField.getText()),
                Double.parseDouble(liabilitiesField.getText()),
                (String) employmentCombo.getSelectedItem(),
                (int) yearsSpinner.getValue()
            );

            dbHandler.updateCustomer(customer);
            JOptionPane.showMessageDialog(this, "Customer updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            refreshData();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int customerId = (int) tableModel.getValueAt(selectedRow, 0);
        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            dbHandler.deleteCustomer(customerId);
            JOptionPane.showMessageDialog(this, "Customer deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            refreshData();
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        incomeField.setText("");
        creditScoreField.setText("");
        liabilitiesField.setText("");
        employmentCombo.setSelectedIndex(0);
        yearsSpinner.setValue(0);
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        List<Customer> customers = dbHandler.getAllCustomers();

        for (Customer customer : customers) {
            tableModel.addRow(new Object[]{
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAnnualIncome(),
                customer.getCreditScore(),
                customer.getExistingLiabilities(),
                customer.getEmploymentStatus(),
                customer.getYearsOfEmployment()
            });
        }
    }
}
