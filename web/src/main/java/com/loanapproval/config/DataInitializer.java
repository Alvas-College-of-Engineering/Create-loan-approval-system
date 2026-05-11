package com.loanapproval.config;

import com.loanapproval.model.Customer;
import com.loanapproval.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Adds demo customers when the web database is empty.
 */
@Component
public class DataInitializer implements CommandLineRunner {
    private final CustomerRepository customerRepository;

    public DataInitializer(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        if (customerRepository.count() > 0) {
            return;
        }

        customerRepository.save(new Customer(
            null,
            "Aarav",
            "Sharma",
            "aarav.sharma@example.com",
            "9876543210",
            85000.0,
            760,
            12000.0,
            "Employed",
            5
        ));

        customerRepository.save(new Customer(
            null,
            "Priya",
            "Mehta",
            "priya.mehta@example.com",
            "9876501234",
            64000.0,
            710,
            18000.0,
            "Self-Employed",
            4
        ));

        customerRepository.save(new Customer(
            null,
            "Rahul",
            "Verma",
            "rahul.verma@example.com",
            "9876512345",
            42000.0,
            635,
            15000.0,
            "Employed",
            2
        ));
    }
}
