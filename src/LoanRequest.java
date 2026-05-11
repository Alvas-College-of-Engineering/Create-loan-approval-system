/**
 * LoanRequest class represents a loan application request
 */
public class LoanRequest {
    private int loanId;
    private int customerId;
    private double loanAmount;
    private int loanTermMonths;
    private String loanType;
    private String purpose;
    private long requestDate;

    public LoanRequest(int loanId, int customerId, double loanAmount, int loanTermMonths,
                      String loanType, String purpose, long requestDate) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.loanAmount = loanAmount;
        this.loanTermMonths = loanTermMonths;
        this.loanType = loanType;
        this.purpose = purpose;
        this.requestDate = requestDate;
    }

    // Getters and Setters
    public int getLoanId() { return loanId; }
    public void setLoanId(int loanId) { this.loanId = loanId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public int getLoanTermMonths() { return loanTermMonths; }
    public void setLoanTermMonths(int loanTermMonths) { this.loanTermMonths = loanTermMonths; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public long getRequestDate() { return requestDate; }
    public void setRequestDate(long requestDate) { this.requestDate = requestDate; }

    @Override
    public String toString() {
        return "LoanRequest{" +
                "loanId=" + loanId +
                ", customerId=" + customerId +
                ", loanAmount=" + loanAmount +
                ", loanTermMonths=" + loanTermMonths +
                ", loanType='" + loanType + '\'' +
                '}';
    }
}
