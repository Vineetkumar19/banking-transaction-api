package com.banking.banking_transaction_api.repository;

import com.banking.banking_transaction_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail( String email);
    boolean existsByEmail(String email);

}
