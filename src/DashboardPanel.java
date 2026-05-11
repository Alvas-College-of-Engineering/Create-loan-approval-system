import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * DashboardPanel - Displays summary statistics and key metrics
 */
public class DashboardPanel extends JPanel {
    private DatabaseHandler dbHandler;
    private JLabel totalCustomersLabel;
    private JLabel totalLoansLabel;
    private JLabel approvedLoansLabel;
    private JLabel rejectedLoansLabel;
    private JLabel avgApprovalScoreLabel;
    private JLabel avgInterestRateLabel;

    public DashboardPanel(DatabaseHandler dbHandler) {
        this.dbHandler = dbHandler;
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        setBackground(new Color(240, 240, 240));

        // Title
        JLabel titleLabel = new JLabel("Dashboard - System Overview");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        // Stats Panel
        JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        statsPanel.setBackground(new Color(240, 240, 240));
        statsPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

        // Total Customers Card
        statsPanel.add(createStatCard("Total Customers", totalCustomersLabel = new JLabel("0")));

        // Total Loans Card
        statsPanel.add(createStatCard("Total Loan Applications", totalLoansLabel = new JLabel("0")));

        // Approved Loans Card
        statsPanel.add(createStatCard("Approved Loans", approvedLoansLabel = new JLabel("0")));

        // Rejected Loans Card
        statsPanel.add(createStatCard("Rejected Loans", rejectedLoansLabel = new JLabel("0")));

        // Avg Approval Score Card
        statsPanel.add(createStatCard("Avg Approval Score", avgApprovalScoreLabel = new JLabel("0.0")));

        // Avg Interest Rate Card
        statsPanel.add(createStatCard("Avg Interest Rate (%)", avgInterestRateLabel = new JLabel("0.0%")));

        add(statsPanel, BorderLayout.CENTER);

        // Refresh Button
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.PLAIN, 12));
        refreshButton.addActionListener(e -> refreshData());
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
        card.setBorder(BorderFactory.createCompoundBorder(
            card.getBorder(),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setForeground(new Color(70, 70, 70));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valueLabel.setForeground(new Color(0, 120, 215));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    public void refreshData() {
        // Get statistics
        List<Customer> customers = dbHandler.getAllCustomers();
        List<ApprovalResult> results = dbHandler.getAllApprovalResults();
        List<ApprovalResult> approvedResults = dbHandler.getApprovalResultsByStatus("APPROVED");
        List<ApprovalResult> rejectedResults = dbHandler.getApprovalResultsByStatus("REJECTED");

        totalCustomersLabel.setText(String.valueOf(customers.size()));
        totalLoansLabel.setText(String.valueOf(dbHandler.getAllLoanRequests().size()));
        approvedLoansLabel.setText(String.valueOf(approvedResults.size()));
        rejectedLoansLabel.setText(String.valueOf(rejectedResults.size()));

        // Calculate averages
        if (!results.isEmpty()) {
            double avgScore = results.stream().mapToDouble(ApprovalResult::getApprovalScore).average().orElse(0);
            double avgRate = results.stream().mapToDouble(ApprovalResult::getInterestRate).average().orElse(0);
            avgApprovalScoreLabel.setText(String.format("%.1f", avgScore));
            avgInterestRateLabel.setText(String.format("%.2f%%", avgRate));
        } else {
            avgApprovalScoreLabel.setText("0.0");
            avgInterestRateLabel.setText("0.00%");
        }
    }
}
