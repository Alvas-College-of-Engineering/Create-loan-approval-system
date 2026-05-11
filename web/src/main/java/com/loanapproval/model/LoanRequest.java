package com.loanapproval.model;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

/**
 * LoanRequest entity for Spring Data JPA
 */
@Entity
@Table(name = "loanrequests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private Integer customerId;
    
    @Column(nullable = false)
    private Double loanAmount;
    
    @Column(nullable = false)
    private Integer loanTermMonths;
    
    @Column(nullable = false)
    private String loanType;
    
    private String purpose;
    
    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
