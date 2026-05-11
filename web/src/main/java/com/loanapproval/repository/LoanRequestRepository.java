package com.loanapproval.repository;

import com.loanapproval.model.LoanRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LoanRequestRepository extends JpaRepository<LoanRequest, Integer> {
    List<LoanRequest> findByCustomerId(Integer customerId);
}
