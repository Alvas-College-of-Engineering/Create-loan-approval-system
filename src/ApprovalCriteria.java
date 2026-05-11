/**
 * ApprovalCriteria class defines the rules and thresholds for loan approval
 */
public class ApprovalCriteria {
    // Income-based criteria
    private double minimumAnnualIncome;
    private double maximumDebtToIncomeRatio;
    
    // Credit score criteria
    private int minimumCreditScore;
    private int excellentCreditScore;
    private int goodCreditScore;
    private int fairCreditScore;
    
    // Employment criteria
    private int minimumYearsOfEmployment;
    private String[] acceptableEmploymentStatus;
    
    // Loan criteria
    private double maximumLoanAmount;
    private double minimumLoanAmount;
    private int maximumLoanTermMonths;
    private int minimumLoanTermMonths;

    public ApprovalCriteria() {
        // Set default criteria
        this.minimumAnnualIncome = 25000;
        this.maximumDebtToIncomeRatio = 0.43;
        
        this.minimumCreditScore = 600;
        this.excellentCreditScore = 750;
        this.goodCreditScore = 700;
        this.fairCreditScore = 650;
        
        this.minimumYearsOfEmployment = 2;
        this.acceptableEmploymentStatus = new String[]{"Employed", "Self-Employed", "Retired"};
        
        this.maximumLoanAmount = 500000;
        this.minimumLoanAmount = 1000;
        this.maximumLoanTermMonths = 360;
        this.minimumLoanTermMonths = 12;
    }

    // Getters and Setters
    public double getMinimumAnnualIncome() { return minimumAnnualIncome; }
    public void setMinimumAnnualIncome(double minimumAnnualIncome) { this.minimumAnnualIncome = minimumAnnualIncome; }

    public double getMaximumDebtToIncomeRatio() { return maximumDebtToIncomeRatio; }
    public void setMaximumDebtToIncomeRatio(double maximumDebtToIncomeRatio) { this.maximumDebtToIncomeRatio = maximumDebtToIncomeRatio; }

    public int getMinimumCreditScore() { return minimumCreditScore; }
    public void setMinimumCreditScore(int minimumCreditScore) { this.minimumCreditScore = minimumCreditScore; }

    public int getExcellentCreditScore() { return excellentCreditScore; }
    public void setExcellentCreditScore(int excellentCreditScore) { this.excellentCreditScore = excellentCreditScore; }

    public int getGoodCreditScore() { return goodCreditScore; }
    public void setGoodCreditScore(int goodCreditScore) { this.goodCreditScore = goodCreditScore; }

    public int getFairCreditScore() { return fairCreditScore; }
    public void setFairCreditScore(int fairCreditScore) { this.fairCreditScore = fairCreditScore; }

    public int getMinimumYearsOfEmployment() { return minimumYearsOfEmployment; }
    public void setMinimumYearsOfEmployment(int minimumYearsOfEmployment) { this.minimumYearsOfEmployment = minimumYearsOfEmployment; }

    public String[] getAcceptableEmploymentStatus() { return acceptableEmploymentStatus; }
    public void setAcceptableEmploymentStatus(String[] acceptableEmploymentStatus) { this.acceptableEmploymentStatus = acceptableEmploymentStatus; }

    public double getMaximumLoanAmount() { return maximumLoanAmount; }
    public void setMaximumLoanAmount(double maximumLoanAmount) { this.maximumLoanAmount = maximumLoanAmount; }

    public double getMinimumLoanAmount() { return minimumLoanAmount; }
    public void setMinimumLoanAmount(double minimumLoanAmount) { this.minimumLoanAmount = minimumLoanAmount; }

    public int getMaximumLoanTermMonths() { return maximumLoanTermMonths; }
    public void setMaximumLoanTermMonths(int maximumLoanTermMonths) { this.maximumLoanTermMonths = maximumLoanTermMonths; }

    public int getMinimumLoanTermMonths() { return minimumLoanTermMonths; }
    public void setMinimumLoanTermMonths(int minimumLoanTermMonths) { this.minimumLoanTermMonths = minimumLoanTermMonths; }

    public boolean isEmploymentStatusAcceptable(String status) {
        for (String acceptable : acceptableEmploymentStatus) {
            if (acceptable.equalsIgnoreCase(status)) {
                return true;
            }
        }
        return false;
    }
}
