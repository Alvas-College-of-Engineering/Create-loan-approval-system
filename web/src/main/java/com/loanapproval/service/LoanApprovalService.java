package com.loanapproval.service;

import com.loanapproval.model.*;
import com.loanapproval.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * LoanApprovalService - Business logic service layer
 */
@Service
public class LoanApprovalService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private LoanRequestRepository loanRequestRepository;
    
    @Autowired
    private ApprovalResultRepository approvalResultRepository;
    
    @Autowired
    private LoanApprovalEngine approvalEngine;
    
    // ============ CUSTOMER OPERATIONS ============
    
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    
    public Customer getCustomerById(Integer id) {
        return customerRepository.findById(id).orElse(null);
    }
    
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    public Customer updateCustomer(Integer id, Customer customerDetails) {
        Optional<Customer> customer = customerRepository.findById(id);
        if (customer.isPresent()) {
            Customer cust = customer.get();
            cust.setFirstName(customerDetails.getFirstName());
            cust.setLastName(customerDetails.getLastName());
            cust.setEmail(customerDetails.getEmail());
            cust.setPhone(customerDetails.getPhone());
            cust.setAnnualIncome(customerDetails.getAnnualIncome());
            cust.setCreditScore(customerDetails.getCreditScore());
            cust.setExistingLiabilities(customerDetails.getExistingLiabilities());
            cust.setEmploymentStatus(customerDetails.getEmploymentStatus());
            cust.setYearsOfEmployment(customerDetails.getYearsOfEmployment());
            return customerRepository.save(cust);
        }
        return null;
    }
    
    public boolean deleteCustomer(Integer id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // ============ LOAN REQUEST OPERATIONS ============
    
    public LoanRequest addLoanRequest(LoanRequest loanRequest) {
        return loanRequestRepository.save(loanRequest);
    }
    
    public LoanRequest getLoanRequestById(Integer id) {
        return loanRequestRepository.findById(id).orElse(null);
    }
    
    public List<LoanRequest> getLoanRequestsByCustomerId(Integer customerId) {
        return loanRequestRepository.findByCustomerId(customerId);
    }
    
    public List<LoanRequest> getAllLoanRequests() {
        return loanRequestRepository.findAll();
    }
    
    // ============ APPROVAL RESULT OPERATIONS ============
    
    public ApprovalResult addApprovalResult(ApprovalResult result) {
        return approvalResultRepository.save(result);
    }
    
    public ApprovalResult getApprovalResultByLoanId(Integer loanId) {
        return approvalResultRepository.findByLoanId(loanId).orElse(null);
    }
    
    public List<ApprovalResult> getAllApprovalResults() {
        return approvalResultRepository.findAll();
    }
    
    public List<ApprovalResult> getApprovalResultsByStatus(String status) {
        return approvalResultRepository.findByStatus(status);
    }

    public ApprovalResult approveLoan(Integer approvalId) {
        Optional<ApprovalResult> existingResult = approvalResultRepository.findById(approvalId);
        if (!existingResult.isPresent()) {
            return null;
        }

        ApprovalResult result = existingResult.get();
        LoanRequest loanRequest = getLoanRequestById(result.getLoanId());

        result.setApproved(true);
        result.setStatus("APPROVED");
        if (loanRequest != null) {
            result.setApprovalAmount(loanRequest.getLoanAmount());
        }
        result.setReason("Manually approved by loan officer.");

        return approvalResultRepository.save(result);
    }

    public ApprovalResult rejectLoan(Integer approvalId) {
        Optional<ApprovalResult> existingResult = approvalResultRepository.findById(approvalId);
        if (!existingResult.isPresent()) {
            return null;
        }

        ApprovalResult result = existingResult.get();
        result.setApproved(false);
        result.setStatus("REJECTED");
        result.setApprovalAmount(0.0);
        result.setReason("Manually rejected by loan officer.");

        return approvalResultRepository.save(result);
    }
    
    // ============ LOAN EVALUATION ============
    
    public ApprovalResult evaluateLoan(Integer customerId, LoanRequest loanRequest) {
        Customer customer = getCustomerById(customerId);
        if (customer == null) {
            return null;
        }
        
        LoanRequest savedLoan = addLoanRequest(loanRequest);
        ApprovalResult result = approvalEngine.evaluateLoan(customer, savedLoan);
        result.setLoanId(savedLoan.getId());
        return addApprovalResult(result);
    }
    
    // ============ STATISTICS ============
    
    public Statistics getStatistics() {
        Statistics stats = new Statistics();
        stats.setTotalCustomers((long) getAllCustomers().size());
        stats.setTotalLoans((long) getAllLoanRequests().size());
        
        List<ApprovalResult> approved = getApprovalResultsByStatus("APPROVED");
        List<ApprovalResult> rejected = getApprovalResultsByStatus("REJECTED");
        
        stats.setApprovedLoans((long) approved.size());
        stats.setRejectedLoans((long) rejected.size());
        
        List<ApprovalResult> allResults = getAllApprovalResults();
        if (!allResults.isEmpty()) {
            double avgScore = allResults.stream()
                .mapToDouble(ApprovalResult::getApprovalScore)
                .average()
                .orElse(0);
            double avgRate = allResults.stream()
                .mapToDouble(ApprovalResult::getInterestRate)
                .average()
                .orElse(0);
            stats.setAverageApprovalScore(avgScore);
            stats.setAverageInterestRate(avgRate);
        }
        
        return stats;
    }
}
