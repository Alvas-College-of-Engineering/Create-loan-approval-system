import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * LoanApprovalApplication - Main window for the Loan Approval System
 */
public class LoanApprovalApplication extends JFrame {
    private DatabaseHandler dbHandler;
    private LoanApprovalEngine approvalEngine;
    private JTabbedPane tabbedPane;
    private CustomerManagementPanel customerPanel;
    private LoanApplicationPanel loanPanel;
    private ApprovalHistoryPanel historyPanel;
    private DashboardPanel dashboardPanel;

    public LoanApprovalApplication() {
        setTitle("Loan Approval System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Initialize components
        dbHandler = new DatabaseHandler();
        approvalEngine = new LoanApprovalEngine();

        // Create UI
        createUI();
    }

    private void createUI() {
        tabbedPane = new JTabbedPane();

        // Dashboard Panel
        dashboardPanel = new DashboardPanel(dbHandler);
        tabbedPane.addTab("Dashboard", createIconPanel(new ImageIcon(), dashboardPanel));

        // Customer Management Panel
        customerPanel = new CustomerManagementPanel(dbHandler);
        tabbedPane.addTab("Customers", createIconPanel(new ImageIcon(), customerPanel));

        // Loan Application Panel
        loanPanel = new LoanApplicationPanel(dbHandler, approvalEngine);
        tabbedPane.addTab("Apply for Loan", createIconPanel(new ImageIcon(), loanPanel));

        // Approval History Panel
        historyPanel = new ApprovalHistoryPanel(dbHandler);
        tabbedPane.addTab("Approval History", createIconPanel(new ImageIcon(), historyPanel));

        add(tabbedPane, BorderLayout.CENTER);

        // Add menu bar
        createMenuBar();
    }

    private JPanel createIconPanel(ImageIcon icon, JPanel contentPanel) {
        return contentPanel;
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> {
            dbHandler.closeConnection();
            System.exit(0);
        });
        fileMenu.add(exitItem);

        // Tools Menu
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem refreshItem = new JMenuItem("Refresh Data");
        refreshItem.addActionListener(e -> refreshAllPanels());
        toolsMenu.add(refreshItem);

        JMenuItem settingsItem = new JMenuItem("Settings");
        settingsItem.addActionListener(e -> openSettingsDialog());
        toolsMenu.add(settingsItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void refreshAllPanels() {
        customerPanel.refreshData();
        loanPanel.refreshData();
        historyPanel.refreshData();
        dashboardPanel.refreshData();
        JOptionPane.showMessageDialog(this, "Data refreshed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void openSettingsDialog() {
        ApprovalCriteria criteria = approvalEngine.getCriteria();
        
        JDialog settingsDialog = new JDialog(this, "Approval Criteria Settings", true);
        settingsDialog.setSize(500, 500);
        settingsDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Minimum Income
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Minimum Annual Income:"), gbc);
        JTextField minIncomeField = new JTextField(String.valueOf(criteria.getMinimumAnnualIncome()), 15);
        gbc.gridx = 1;
        panel.add(minIncomeField, gbc);

        // Minimum Credit Score
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Minimum Credit Score:"), gbc);
        JTextField minCreditField = new JTextField(String.valueOf(criteria.getMinimumCreditScore()), 15);
        gbc.gridx = 1;
        panel.add(minCreditField, gbc);

        // Maximum Debt-to-Income Ratio
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Max Debt-to-Income Ratio:"), gbc);
        JTextField maxDtiField = new JTextField(String.valueOf(criteria.getMaximumDebtToIncomeRatio()), 15);
        gbc.gridx = 1;
        panel.add(maxDtiField, gbc);

        // Minimum Years of Employment
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Minimum Years of Employment:"), gbc);
        JTextField minYearsField = new JTextField(String.valueOf(criteria.getMinimumYearsOfEmployment()), 15);
        gbc.gridx = 1;
        panel.add(minYearsField, gbc);

        // Maximum Loan Amount
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Maximum Loan Amount:"), gbc);
        JTextField maxLoanField = new JTextField(String.valueOf(criteria.getMaximumLoanAmount()), 15);
        gbc.gridx = 1;
        panel.add(maxLoanField, gbc);

        JScrollPane scrollPane = new JScrollPane(panel);
        settingsDialog.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(e -> {
            try {
                criteria.setMinimumAnnualIncome(Double.parseDouble(minIncomeField.getText()));
                criteria.setMinimumCreditScore(Integer.parseInt(minCreditField.getText()));
                criteria.setMaximumDebtToIncomeRatio(Double.parseDouble(maxDtiField.getText()));
                criteria.setMinimumYearsOfEmployment(Integer.parseInt(minYearsField.getText()));
                criteria.setMaximumLoanAmount(Double.parseDouble(maxLoanField.getText()));
                
                JOptionPane.showMessageDialog(settingsDialog, "Settings updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                settingsDialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(settingsDialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> settingsDialog.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        settingsDialog.add(buttonPanel, BorderLayout.SOUTH);

        settingsDialog.setVisible(true);
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "Loan Approval System v1.0\n\n" +
                "A comprehensive system for evaluating and processing loan applications.\n\n" +
                "Features:\n" +
                "- Customer management\n" +
                "- Dynamic loan evaluation\n" +
                "- Interest rate calculation\n" +
                "- Approval history tracking",
                "About Loan Approval System",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoanApprovalApplication app = new LoanApprovalApplication();
            app.setVisible(true);
        });
    }
}
