/**
 * ApprovalResult class represents the outcome of a loan approval evaluation
 */
public class ApprovalResult {
    private int loanId;
    private boolean approved;
    private String status;
    private double approvalAmount;
    private double interestRate;
    private String reason;
    private int approvalScore;

    public ApprovalResult(int loanId, boolean approved, String status, 
                         double approvalAmount, double interestRate, 
                         String reason, int approvalScore) {
        this.loanId = loanId;
        this.approved = approved;
        this.status = status;
        this.approvalAmount = approvalAmount;
        this.interestRate = interestRate;
        this.reason = reason;
        this.approvalScore = approvalScore;
    }

    // Getters and Setters
    public int getLoanId() { return loanId; }
    public void setLoanId(int loanId) { this.loanId = loanId; }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getApprovalAmount() { return approvalAmount; }
    public void setApprovalAmount(double approvalAmount) { this.approvalAmount = approvalAmount; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public int getApprovalScore() { return approvalScore; }
    public void setApprovalScore(int approvalScore) { this.approvalScore = approvalScore; }

    @Override
    public String toString() {
        return "ApprovalResult{" +
                "loanId=" + loanId +
                ", approved=" + approved +
                ", status='" + status + '\'' +
                ", approvalAmount=" + approvalAmount +
                ", interestRate=" + interestRate +
                ", approvalScore=" + approvalScore +
                '}';
    }
}
