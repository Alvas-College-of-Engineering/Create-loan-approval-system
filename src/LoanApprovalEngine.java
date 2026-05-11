/**
 * LoanApprovalEngine class contains the business logic for evaluating loan applications
 */
public class LoanApprovalEngine {
    private ApprovalCriteria criteria;

    public LoanApprovalEngine() {
        this.criteria = new ApprovalCriteria();
    }

    public LoanApprovalEngine(ApprovalCriteria criteria) {
        this.criteria = criteria;
    }

    /**
     * Evaluates a loan request and returns the approval result
     */
    public ApprovalResult evaluateLoan(Customer customer, LoanRequest loanRequest) {
        int approvalScore = 0;
        StringBuilder reasons = new StringBuilder();
        boolean approved = true;

        // 1. Check Income
        if (customer.getAnnualIncome() < criteria.getMinimumAnnualIncome()) {
            approved = false;
            reasons.append("Annual income is below minimum requirement. ");
        } else {
            approvalScore += 25;
        }

        // 2. Check Credit Score
        int creditScore = customer.getCreditScore();
        if (creditScore < criteria.getMinimumCreditScore()) {
            approved = false;
            reasons.append("Credit score is below minimum requirement. ");
        } else if (creditScore >= criteria.getExcellentCreditScore()) {
            approvalScore += 30;
        } else if (creditScore >= criteria.getGoodCreditScore()) {
            approvalScore += 25;
        } else if (creditScore >= criteria.getFairCreditScore()) {
            approvalScore += 15;
        } else {
            approvalScore += 10;
        }

        // 3. Check Debt-to-Income Ratio
        double debtToIncomeRatio = customer.getExistingLiabilities() / customer.getAnnualIncome();
        if (debtToIncomeRatio > criteria.getMaximumDebtToIncomeRatio()) {
            approved = false;
            reasons.append("Debt-to-income ratio is too high. ");
        } else if (debtToIncomeRatio < 0.20) {
            approvalScore += 20;
        } else if (debtToIncomeRatio < 0.35) {
            approvalScore += 15;
        }

        // 4. Check Employment Status
        if (!criteria.isEmploymentStatusAcceptable(customer.getEmploymentStatus())) {
            approved = false;
            reasons.append("Employment status is not acceptable. ");
        } else if (customer.getYearsOfEmployment() >= criteria.getMinimumYearsOfEmployment()) {
            approvalScore += 15;
        } else if (customer.getYearsOfEmployment() >= 1) {
            approvalScore += 5;
        } else {
            approved = false;
            reasons.append("Insufficient employment history. ");
        }

        // 5. Check Loan Amount
        if (loanRequest.getLoanAmount() < criteria.getMinimumLoanAmount() ||
            loanRequest.getLoanAmount() > criteria.getMaximumLoanAmount()) {
            approved = false;
            reasons.append("Loan amount is outside acceptable range. ");
        } else {
            approvalScore += 10;
        }

        // 6. Check Loan Term
        if (loanRequest.getLoanTermMonths() < criteria.getMinimumLoanTermMonths() ||
            loanRequest.getLoanTermMonths() > criteria.getMaximumLoanTermMonths()) {
            approved = false;
            reasons.append("Loan term is outside acceptable range. ");
        }

        // 7. Check if requested amount is reasonable based on income
        double loanToIncomeRatio = loanRequest.getLoanAmount() / customer.getAnnualIncome();
        if (loanToIncomeRatio > 3.0) {
            approved = false;
            reasons.append("Requested loan amount is too high relative to income. ");
        }

        // Calculate interest rate based on approval score and credit score
        double interestRate = calculateInterestRate(creditScore, approvalScore);

        // Determine approval amount
        double approvalAmount = 0;
        String status = "REJECTED";

        if (approved) {
            approvalAmount = loanRequest.getLoanAmount();
            status = "APPROVED";
        } else if (approvalScore >= 40) {
            // Conditional approval with reduced amount
            approvalAmount = loanRequest.getLoanAmount() * 0.75;
            status = "CONDITIONAL";
            approved = true;
        } else {
            status = "REJECTED";
            if (reasons.length() == 0) {
                reasons.append("Application does not meet approval criteria.");
            }
        }

        return new ApprovalResult(
            loanRequest.getLoanId(),
            approved,
            status,
            approvalAmount,
            interestRate,
            reasons.toString().trim(),
            approvalScore
        );
    }

    /**
     * Calculates interest rate based on credit score and approval score
     */
    private double calculateInterestRate(int creditScore, int approvalScore) {
        double baseRate = 5.0;
        double adjustment = 0;

        if (creditScore >= criteria.getExcellentCreditScore()) {
            adjustment = -1.5;
        } else if (creditScore >= criteria.getGoodCreditScore()) {
            adjustment = -0.75;
        } else if (creditScore >= criteria.getFairCreditScore()) {
            adjustment = 0.5;
        } else {
            adjustment = 1.5;
        }

        return Math.max(3.0, baseRate + adjustment);
    }

    // Getters and Setters
    public ApprovalCriteria getCriteria() { return criteria; }
    public void setCriteria(ApprovalCriteria criteria) { this.criteria = criteria; }
}
