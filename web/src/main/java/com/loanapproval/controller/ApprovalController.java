package com.loanapproval.controller;

import com.loanapproval.model.ApprovalResult;
import com.loanapproval.service.LoanApprovalService;
import com.loanapproval.service.Statistics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST API Controller for Approval Results and reporting
 */
@RestController
@RequestMapping("/api/approvals")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ApprovalController {
    
    @Autowired
    private LoanApprovalService loanApprovalService;
    
    @GetMapping
    public ResponseEntity<List<ApprovalResult>> getAllApprovals() {
        return ResponseEntity.ok(loanApprovalService.getAllApprovalResults());
    }
    
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<ApprovalResult> getApprovalByLoanId(@PathVariable Integer loanId) {
        ApprovalResult result = loanApprovalService.getApprovalResultByLoanId(loanId);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ApprovalResult>> getApprovalsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(loanApprovalService.getApprovalResultsByStatus(status));
    }
    
    @GetMapping("/statistics")
    public ResponseEntity<Statistics> getStatistics() {
        return ResponseEntity.ok(loanApprovalService.getStatistics());
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<ApprovalResult> approveLoan(@PathVariable Integer id) {
        ApprovalResult result = loanApprovalService.approveLoan(id);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<ApprovalResult> rejectLoan(@PathVariable Integer id) {
        ApprovalResult result = loanApprovalService.rejectLoan(id);
        if (result != null) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
}
