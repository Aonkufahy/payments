package com.example.payment.Service;

import com.example.payment.model.Customer;
import com.example.payment.controller.CustomerController;
import com.example.payment.repository.CustomerRepository;
import com.example.payment.util.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;
    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);
    public ApiResponse<String> create( Customer customer) {
        log.info("Creating customer ");

        if (customer.getEmail() == null ) {
            log.info("Email can't be null ");
            return new ApiResponse<>("Failed", "Email is required", customer.toString());

        }
        if ( customer.getPhone() == null){
            log.info("Phone can't be null ");
            return new ApiResponse<>("Failed", "Phone is required", customer.toString());

        }


        if (!isValidEmail(customer.getEmail())) {
            log.error("Invalid email format");
            return new ApiResponse<>("Failed", "Email is Invalid", customer.getEmail());

        }

        if (repository.existsByEmail(customer.getEmail())) {
            log.info("Email already exists ");

            return new ApiResponse<>("Failed", "Email Exists", customer.getEmail());

        }

        if (repository.existsByPhone(customer.getPhone())) {
            log.info("Phone already exists ");
            HttpStatus.BAD_REQUEST.value();
            return new ApiResponse<>("Failed", "Phone Exists", customer.getPhone());

        }

        log.info("Customer created");
        customer.setCreatedAt(LocalDateTime.now());
        repository.save(customer);
        HttpStatus.CREATED.value();
        return new ApiResponse<>("Success", "Customer Created Successfully", customer.toString());

    }

    public boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+[.]+[A-Za-z]{2,3}+$";
        return email.matches(emailRegex);
    }

    public ApiResponse<List<Customer>> getAll() {
        log.info("Finding all customers ");
        return new ApiResponse<>("Success", "Here All Customers",repository.findAll());

    }


    public ApiResponse<Optional<Customer>> getById( Long id) {
        log.info("Getting customer with id " + id);
        if (repository.existsById(id)) {
            return new ApiResponse<>("Success", "The Customer With The ID:" + id, repository.findById(id));
        }else{
            return new ApiResponse<>("Failed", "Customer with ID:" + id + " not found", Optional.empty());
        }

    }


    public ApiResponse<Optional<Customer>> deleteCustomer(Long id) {

        log.info("Deleting customer with id " + id);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return new ApiResponse<>("Success", "Delete the customer with the ID:" + id, repository.findById(id));
        }else{
            return new ApiResponse<>("Failed", "Customer with ID:" + id + " not found", Optional.empty());
        }

    }
}
