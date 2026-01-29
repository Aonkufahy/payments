package com.example.payment.repository;


import com.example.payment.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    Customer findByPhone(String phone);
    Customer findByEmail(String email);
}

