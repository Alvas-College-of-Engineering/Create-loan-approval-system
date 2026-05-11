package com.loanapproval.model;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * ApprovalResult entity for Spring Data JPA
 */
@Entity
@Table(name = "approvalresults")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private Integer loanId;
    
    @Column(nullable = false)
    private Boolean approved;
    
    @Column(nullable = false)
    private String status; // APPROVED, REJECTED, CONDITIONAL
    
    @Column(nullable = false)
    private Double approvalAmount;
    
    @Column(nullable = false)
    private Double interestRate;
    
    @Column(length = 1000)
    private String reason;
    
    @Column(nullable = false)
    private Integer approvalScore;
    
    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
