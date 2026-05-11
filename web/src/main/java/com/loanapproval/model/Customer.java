package com.loanapproval.model;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Customer entity for Spring Data JPA
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    private String email;
    private String phone;
    
    @Column(nullable = false)
    private Double annualIncome;
    
    @Column(nullable = false)
    private Integer creditScore;
    
    @Column(nullable = false)
    private Double existingLiabilities;
    
    @Column(nullable = false)
    private String employmentStatus;
    
    @Column(nullable = false)
    private Integer yearsOfEmployment;
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
