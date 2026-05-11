// API Base URL
const API_URL = 'http://localhost:8080/api';

// Initialize on page load
document.addEventListener('DOMContentLoaded', function() {
    setupTabNavigation();
    loadCustomers();
    loadCustomersForLoan();
    refreshDashboard();
});

// Tab Navigation
function setupTabNavigation() {
    const navLinks = document.querySelectorAll('.nav-link');
    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            const tabName = this.getAttribute('data-tab');
            switchTab(tabName);
        });
    });
}

function switchTab(tabName) {
    // Hide all tabs
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });

    // Remove active class from all nav links
    document.querySelectorAll('.nav-link').forEach(link => {
        link.classList.remove('active');
    });

    // Show selected tab
    document.getElementById(tabName).classList.add('active');

    // Add active class to clicked nav link
    document.querySelector(`[data-tab="${tabName}"]`).classList.add('active');

    // Refresh data when switching tabs
    if (tabName === 'customers') {
        loadCustomers();
    } else if (tabName === 'approvals') {
        loadApprovals();
    } else if (tabName === 'dashboard') {
        refreshDashboard();
    } else if (tabName === 'loans') {
        loadCustomersForLoan();
    }
}

// ===== DASHBOARD =====
async function refreshDashboard() {
    try {
        const response = await fetch(`${API_URL}/approvals/statistics`);
        const stats = await response.json();

        document.getElementById('totalCustomers').textContent = stats.totalCustomers || 0;
        document.getElementById('totalLoans').textContent = stats.totalLoans || 0;
        document.getElementById('approvedLoans').textContent = stats.approvedLoans || 0;
        document.getElementById('rejectedLoans').textContent = stats.rejectedLoans || 0;
        document.getElementById('avgScore').textContent = (stats.averageApprovalScore || 0).toFixed(1);
        document.getElementById('avgRate').textContent = (stats.averageInterestRate || 0).toFixed(2) + '%';
    } catch (error) {
        console.error('Error loading dashboard:', error);
        showMessage('Error loading dashboard data', 'error');
    }
}

// ===== CUSTOMERS =====
async function loadCustomers() {
    try {
        const response = await fetch(`${API_URL}/customers`);
        const customers = await response.json();

        const tableBody = document.getElementById('customerTableBody');
        tableBody.innerHTML = '';

        customers.forEach(customer => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${customer.id}</td>
                <td>${customer.firstName} ${customer.lastName}</td>
                <td>${customer.email || '-'}</td>
                <td>${customer.phone || '-'}</td>
                <td>$${customer.annualIncome.toFixed(2)}</td>
                <td>${customer.creditScore}</td>
                <td>$${customer.existingLiabilities.toFixed(2)}</td>
                <td>${customer.employmentStatus}</td>
                <td>${customer.yearsOfEmployment}</td>
                <td>
                    <button class="btn btn-danger" onclick="deleteCustomer(${customer.id})">Delete</button>
                </td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading customers:', error);
        showMessage('Error loading customers', 'error');
    }
}

async function addCustomer() {
    try {
        const customer = {
            firstName: document.getElementById('firstName').value,
            lastName: document.getElementById('lastName').value,
            email: document.getElementById('email').value,
            phone: document.getElementById('phone').value,
            annualIncome: parseFloat(document.getElementById('annualIncome').value),
            creditScore: parseInt(document.getElementById('creditScore').value),
            existingLiabilities: parseFloat(document.getElementById('existingLiabilities').value),
            employmentStatus: document.getElementById('employmentStatus').value,
            yearsOfEmployment: parseInt(document.getElementById('yearsOfEmployment').value)
        };

        const response = await fetch(`${API_URL}/customers`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(customer)
        });

        if (response.ok) {
            showMessage('Customer added successfully!', 'success');
            clearCustomerForm();
            loadCustomers();
            loadCustomersForLoan();
        } else {
            showMessage('Error adding customer', 'error');
        }
    } catch (error) {
        console.error('Error adding customer:', error);
        showMessage('Error adding customer', 'error');
    }
}

function clearCustomerForm() {
    document.getElementById('customerForm').reset();
}

async function deleteCustomer(id) {
    if (confirm('Are you sure you want to delete this customer?')) {
        try {
            const response = await fetch(`${API_URL}/customers/${id}`, {
                method: 'DELETE'
            });

            if (response.ok) {
                showMessage('Customer deleted successfully!', 'success');
                loadCustomers();
            } else {
                showMessage('Error deleting customer', 'error');
            }
        } catch (error) {
            console.error('Error deleting customer:', error);
            showMessage('Error deleting customer', 'error');
        }
    }
}

// ===== LOANS =====
async function loadCustomersForLoan() {
    try {
        const response = await fetch(`${API_URL}/customers`);
        const customers = await response.json();

        const select = document.getElementById('customerSelect');
        select.innerHTML = '<option value="">-- Select Customer --</option>';

        if (customers.length === 0) {
            select.innerHTML = '<option value="">No customers found</option>';
            return;
        }

        customers.forEach(customer => {
            const option = document.createElement('option');
            option.value = customer.id;
            option.textContent = `${customer.id} - ${customer.firstName} ${customer.lastName}`;
            select.appendChild(option);
        });
    } catch (error) {
        console.error('Error loading customers for loan:', error);
    }
}

async function submitLoan() {
    try {
        const customerId = parseInt(document.getElementById('customerSelect').value);
        if (!customerId) {
            showMessage('Please select a customer', 'error');
            return;
        }

        const loanRequest = {
            customerId: customerId,
            loanAmount: parseFloat(document.getElementById('loanAmount').value),
            loanTermMonths: parseInt(document.getElementById('loanTerm').value),
            loanType: document.getElementById('loanType').value,
            purpose: document.getElementById('loanPurpose').value
        };

        const response = await fetch(`${API_URL}/loans/evaluate?customerId=${customerId}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(loanRequest)
        });

        if (response.ok) {
            const result = await response.json();
            displayApprovalResult(result);
            refreshDashboard();
            loadApprovals();
        } else {
            showMessage('Error processing loan application', 'error');
        }
    } catch (error) {
        console.error('Error submitting loan:', error);
        showMessage('Error processing loan application', 'error');
    }
}

function displayApprovalResult(result) {
    const resultSection = document.getElementById('resultSection');
    const resultDiv = document.getElementById('approvalResult');

    const statusClass = result.approved ? 'status-approved' : 'status-rejected';
    const statusBadge = result.status === 'APPROVED' ? '✓ APPROVED' : 
                       result.status === 'REJECTED' ? '✗ REJECTED' : 
                       '⚠ CONDITIONAL';

    const resultText = `
================================
    LOAN APPROVAL RESULT
================================

DECISION:
${statusBadge}

DETAILS:
--------
Loan ID: ${result.loanId}
Status: ${result.status}
Approval Score: ${result.approvalScore}/100

FINANCIAL TERMS:
----------------
Approved Amount: $${result.approvalAmount.toFixed(2)}
Interest Rate: ${result.interestRate.toFixed(2)}%

REASON:
-------
${result.reason || 'Application approved successfully'}

================================
Generated: ${new Date().toLocaleString()}
================================
    `;

    resultDiv.textContent = resultText;
    resultSection.style.display = 'block';
    clearLoanForm();
}

function clearLoanForm() {
    document.getElementById('loanForm').reset();
}

// ===== APPROVALS =====
async function loadApprovals() {
    try {
        const statusFilter = document.getElementById('statusFilter').value;
        let url = `${API_URL}/approvals`;
        if (statusFilter) {
            url += `/status/${statusFilter}`;
        }

        const response = await fetch(url);
        const approvals = await response.json();

        const tableBody = document.getElementById('approvalsTableBody');
        tableBody.innerHTML = '';

        approvals.forEach(approval => {
            const statusClass = `status-${approval.status.toLowerCase()}`;
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${approval.loanId}</td>
                <td>${approval.id}</td>
                <td>$${approval.approvalAmount.toFixed(2)}</td>
                <td><span class="status-badge ${statusClass}">${approval.status}</span></td>
                <td>$${approval.approvalAmount.toFixed(2)}</td>
                <td>${approval.interestRate.toFixed(2)}%</td>
                <td>${approval.approvalScore}</td>
                <td>
                    <div class="action-buttons">
                        <button class="btn btn-secondary btn-small" onclick="showDetails(${approval.id})">View</button>
                        <button class="btn btn-success btn-small" onclick="updateApprovalStatus(${approval.id}, 'approve')">Approve</button>
                        <button class="btn btn-danger btn-small" onclick="updateApprovalStatus(${approval.id}, 'reject')">Reject</button>
                    </div>
                </td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading approvals:', error);
        showMessage('Error loading approvals', 'error');
    }
}

function filterApprovals() {
    loadApprovals();
}

async function updateApprovalStatus(approvalId, action) {
    const label = action === 'approve' ? 'approve' : 'reject';
    if (!confirm(`Are you sure you want to ${label} this loan?`)) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/approvals/${approvalId}/${action}`, {
            method: 'PUT'
        });

        if (response.ok) {
            const updated = await response.json();
            showMessage(`Loan ${updated.status.toLowerCase()} successfully!`, 'success');
            loadApprovals();
            refreshDashboard();
            showDetails(updated.id);
        } else {
            showMessage(`Error trying to ${label} loan`, 'error');
        }
    } catch (error) {
        console.error(`Error trying to ${label} loan:`, error);
        showMessage(`Error trying to ${label} loan`, 'error');
    }
}

function showDetails(approvalId) {
    // Fetch and display approval details
    const detailsSection = document.getElementById('detailsSection');
    detailsSection.style.display = 'block';
    
    fetch(`${API_URL}/approvals`)
        .then(r => r.json())
        .then(approvals => {
            const approval = approvals.find(a => a.id === approvalId);
            if (approval) {
                const detailsText = `
Approval ID: ${approval.id}
Loan ID: ${approval.loanId}
Status: ${approval.status}
Approved: ${approval.approved ? 'Yes' : 'No'}
Approval Score: ${approval.approvalScore}/100

APPROVED AMOUNT: $${approval.approvalAmount.toFixed(2)}
INTEREST RATE: ${approval.interestRate.toFixed(2)}%

DECISION REASON:
${approval.reason}

Created: ${new Date(approval.createdAt).toLocaleString()}
                `;
                document.getElementById('approvalDetails').textContent = detailsText;
            }
        });
}

async function exportToCSV() {
    try {
        const response = await fetch(`${API_URL}/approvals`);
        const approvals = await response.json();

        let csv = 'Loan ID,Status,Approved,Approval Amount,Interest Rate,Approval Score,Reason\n';
        approvals.forEach(approval => {
            csv += `${approval.loanId},${approval.status},${approval.approved ? 'Yes' : 'No'},${approval.approvalAmount},${approval.interestRate},${approval.approvalScore},"${approval.reason}"\n`;
        });

        const link = document.createElement('a');
        const blob = new Blob([csv], { type: 'text/csv' });
        link.href = URL.createObjectURL(blob);
        link.download = `loan_approvals_${new Date().getTime()}.csv`;
        link.click();

        showMessage('CSV exported successfully!', 'success');
    } catch (error) {
        console.error('Error exporting CSV:', error);
        showMessage('Error exporting CSV', 'error');
    }
}

// ===== UTILITY FUNCTIONS =====
function showMessage(message, type) {
    // Create a simple alert for now, can be enhanced with a toast notification system
    const alertDiv = document.createElement('div');
    alertDiv.className = type;
    alertDiv.textContent = message;
    alertDiv.style.position = 'fixed';
    alertDiv.style.top = '20px';
    alertDiv.style.right = '20px';
    alertDiv.style.padding = '15px 20px';
    alertDiv.style.borderRadius = '5px';
    alertDiv.style.zIndex = '9999';
    
    document.body.appendChild(alertDiv);

    setTimeout(() => {
        alertDiv.remove();
    }, 5000);
}
