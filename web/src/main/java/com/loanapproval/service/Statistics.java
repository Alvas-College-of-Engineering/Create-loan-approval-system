package com.loanapproval.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Statistics DTO for dashboard data
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Statistics {
    private Long totalCustomers;
    private Long totalLoans;
    private Long approvedLoans;
    private Long rejectedLoans;
    private Double averageApprovalScore;
    private Double averageInterestRate;
}
