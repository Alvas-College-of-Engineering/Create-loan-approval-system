package com.loanapproval.repository;

import com.loanapproval.model.ApprovalResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApprovalResultRepository extends JpaRepository<ApprovalResult, Integer> {
    Optional<ApprovalResult> findByLoanId(Integer loanId);
    List<ApprovalResult> findByStatus(String status);
}
