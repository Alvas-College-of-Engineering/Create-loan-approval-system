import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * ApprovalHistoryPanel - Displays history of loan approvals
 */
public class ApprovalHistoryPanel extends JPanel {
    private DatabaseHandler dbHandler;
    private JTable historyTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> statusFilter;
    private JTextArea detailsArea;

    public ApprovalHistoryPanel(DatabaseHandler dbHandler) {
        this.dbHandler = dbHandler;
        initializeUI();
        refreshData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Top Panel - Filter
        add(createFilterPanel(), BorderLayout.NORTH);

        // Middle Panel - Table and Details
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createTablePanel(), createDetailsPanel());
        splitPane.setDividerLocation(600);
        add(splitPane, BorderLayout.CENTER);

        // Bottom Panel - Buttons
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Filter"));

        filterPanel.add(new JLabel("Status:"));
        statusFilter = new JComboBox<>(new String[]{"All", "APPROVED", "REJECTED", "CONDITIONAL"});
        statusFilter.addActionListener(e -> filterByStatus());
        filterPanel.add(statusFilter);

        return filterPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Approval History"));

        String[] columns = {"Loan ID", "Customer ID", "Loan Amount", "Status", "Approval Amount", "Interest Rate", "Score"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);
        historyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        historyTable.setRowHeight(25);
        historyTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && historyTable.getSelectedRow() != -1) {
                loadApprovalDetails();
            }
        });

        JScrollPane scrollPane = new JScrollPane(historyTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private JPanel createDetailsPanel() {
        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Approval Details"));

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Courier New", Font.PLAIN, 11));
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        return detailsPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshData());

        JButton exportButton = new JButton("Export to CSV");
        exportButton.addActionListener(e -> exportToCSV());

        JButton clearButton = new JButton("Clear Details");
        clearButton.addActionListener(e -> detailsArea.setText(""));

        buttonPanel.add(refreshButton);
        buttonPanel.add(exportButton);
        buttonPanel.add(clearButton);

        return buttonPanel;
    }

    private void loadApprovalDetails() {
        int selectedRow = historyTable.getSelectedRow();
        if (selectedRow != -1) {
            int loanId = (int) tableModel.getValueAt(selectedRow, 0);
            ApprovalResult result = dbHandler.getApprovalResultByLoanId(loanId);

            if (result != null) {
                StringBuilder details = new StringBuilder();
                details.append("LOAN ID: ").append(result.getLoanId()).append("\n");
                details.append("STATUS: ").append(result.getStatus()).append("\n");
                details.append("APPROVED: ").append(result.isApproved() ? "YES" : "NO").append("\n");
                details.append("APPROVAL SCORE: ").append(result.getApprovalScore()).append("/100\n");
                details.append("APPROVAL AMOUNT: $").append(String.format("%.2f", result.getApprovalAmount())).append("\n");
                details.append("INTEREST RATE: ").append(String.format("%.2f%%", result.getInterestRate())).append("\n");
                details.append("\nREASON:\n");
                details.append(result.getReason()).append("\n");

                detailsArea.setText(details.toString());
            }
        }
    }

    private void filterByStatus() {
        tableModel.setRowCount(0);
        List<ApprovalResult> results;

        String selectedStatus = (String) statusFilter.getSelectedItem();
        if ("All".equals(selectedStatus)) {
            results = dbHandler.getAllApprovalResults();
        } else {
            results = dbHandler.getApprovalResultsByStatus(selectedStatus);
        }

        for (ApprovalResult result : results) {
            LoanRequest request = dbHandler.getLoanRequestById(result.getLoanId());
            if (request != null) {
                tableModel.addRow(new Object[]{
                    result.getLoanId(),
                    request.getCustomerId(),
                    String.format("%.2f", request.getLoanAmount()),
                    result.getStatus(),
                    String.format("%.2f", result.getApprovalAmount()),
                    String.format("%.2f%%", result.getInterestRate()),
                    result.getApprovalScore()
                });
            }
        }
    }

    private void exportToCSV() {
        try {
            String fileName = "loan_approvals_" + System.currentTimeMillis() + ".csv";
            java.io.PrintWriter writer = new java.io.PrintWriter(fileName);

            // Write header
            writer.println("Loan ID,Customer ID,Loan Amount,Status,Approval Amount,Interest Rate,Approval Score,Reason");

            // Write data
            for (ApprovalResult result : dbHandler.getAllApprovalResults()) {
                LoanRequest request = dbHandler.getLoanRequestById(result.getLoanId());
                if (request != null) {
                    writer.println(String.format("%d,%d,%.2f,%s,%.2f,%.2f,%d,\"%s\"",
                        result.getLoanId(),
                        request.getCustomerId(),
                        request.getLoanAmount(),
                        result.getStatus(),
                        result.getApprovalAmount(),
                        result.getInterestRate(),
                        result.getApprovalScore(),
                        result.getReason()
                    ));
                }
            }

            writer.close();
            JOptionPane.showMessageDialog(this, "Data exported to " + fileName, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error exporting data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refreshData() {
        filterByStatus();
    }
}
