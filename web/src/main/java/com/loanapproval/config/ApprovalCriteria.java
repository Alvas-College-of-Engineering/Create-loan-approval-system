package com.loanapproval.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

/**
 * ApprovalCriteria configuration for loan evaluation
 */
@Component
@Getter
@Setter
public class ApprovalCriteria {
    private Double minimumAnnualIncome = 25000.0;
    private Double maximumDebtToIncomeRatio = 0.43;
    
    private Integer minimumCreditScore = 600;
    private Integer excellentCreditScore = 750;
    private Integer goodCreditScore = 700;
    private Integer fairCreditScore = 650;
    
    private Integer minimumYearsOfEmployment = 2;
    private String[] acceptableEmploymentStatus = {"Employed", "Self-Employed", "Retired"};
    
    private Double maximumLoanAmount = 500000.0;
    private Double minimumLoanAmount = 1000.0;
    private Integer maximumLoanTermMonths = 360;
    private Integer minimumLoanTermMonths = 12;
    
    public boolean isEmploymentStatusAcceptable(String status) {
        for (String acceptable : acceptableEmploymentStatus) {
            if (acceptable.equalsIgnoreCase(status)) {
                return true;
            }
        }
        return false;
    }
}
