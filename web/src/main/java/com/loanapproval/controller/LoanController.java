package com.loanapproval.controller;

import com.loanapproval.model.ApprovalResult;
import com.loanapproval.model.LoanRequest;
import com.loanapproval.service.LoanApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST API Controller for Loan operations and approval
 */
@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "*", maxAge = 3600)
public class LoanController {
    
    @Autowired
    private LoanApprovalService loanApprovalService;
    
    @GetMapping
    public ResponseEntity<List<LoanRequest>> getAllLoans() {
        return ResponseEntity.ok(loanApprovalService.getAllLoanRequests());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LoanRequest> getLoanById(@PathVariable Integer id) {
        LoanRequest loan = loanApprovalService.getLoanRequestById(id);
        if (loan != null) {
            return ResponseEntity.ok(loan);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanRequest>> getLoansByCustomerId(@PathVariable Integer customerId) {
        return ResponseEntity.ok(loanApprovalService.getLoanRequestsByCustomerId(customerId));
    }
    
    @PostMapping
    public ResponseEntity<LoanRequest> createLoan(@RequestBody LoanRequest loanRequest) {
        LoanRequest saved = loanApprovalService.addLoanRequest(loanRequest);
        return ResponseEntity.ok(saved);
    }
    
    @PostMapping("/evaluate")
    public ResponseEntity<ApprovalResult> evaluateLoan(
            @RequestParam Integer customerId,
            @RequestBody LoanRequest loanRequest) {
        ApprovalResult result = loanApprovalService.evaluateLoan(customerId, loanRequest);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
}
