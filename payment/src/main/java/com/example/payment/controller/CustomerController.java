package com.example.payment.controller;

import com.example.payment.model.Customer;
import com.example.payment.Service.CustomerService;
import com.example.payment.repository.CustomerRepository;

import com.example.payment.util.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer API", description = "Manage customers")
public class CustomerController {
    private final CustomerService customerService;
    @Autowired
    private CustomerRepository repository;

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Operation(summary = "Create a new customer")
    @PostMapping
    public ApiResponse<String> create(@RequestBody Customer customer) {
        return customerService.create(customer);

    }

    private boolean isValidEmail(String email) {
        return customerService.isValidEmail(email);
    }

    @Operation(summary = "Get all customers")
    @GetMapping
    public ApiResponse<List<Customer>> getAll() {
        return customerService.getAll();

    }

    @Operation(summary = "Get customer by ID")
    @GetMapping("/{id}")
    public ApiResponse<Optional<Customer>> getById(@PathVariable Long id) {
        return customerService.getById(id);

    }

    @Operation(summary = "Delete customer by ID")
    @DeleteMapping("/{id}")
    public ApiResponse<Optional<Customer>> deleteCustomer(@PathVariable Long id) {

       return deleteCustomer(id);

    }

}