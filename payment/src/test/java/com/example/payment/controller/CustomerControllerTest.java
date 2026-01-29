package com.example.payment.controller;

import com.example.payment.model.Customer;
import com.example.payment.repository.CustomerRepository;
import com.example.payment.util.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CustomerControllerTest {

    @InjectMocks
    private CustomerController customerController;

    @Mock
    private CustomerRepository customerRepository;

    private Customer customer;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        customer = new Customer();
        customer.setId(1L);
        customer.setEmail("john.doe@example.com");
        customer.setPhone("1234567890");
        customer.setCreatedAt(LocalDateTime.now());
    }

    @Test
    public void testCreateCustomer_Success() {
        when(customerRepository.existsByEmail(customer.getEmail())).thenReturn(false);
        when(customerRepository.existsByPhone(customer.getPhone())).thenReturn(false);
        when(customerRepository.save(any(Customer.class))).thenReturn(customer);

        ApiResponse<String> response = customerController.create(customer);

        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("Customer Created Successfully");

        // Verify that the customer was saved
        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepository).save(customerCaptor.capture());
        assertThat(customerCaptor.getValue().getEmail()).isEqualTo(customer.getEmail());
    }

    @Test
    public void testCreateCustomer_NullEmail() {
        customer.setEmail(null);

        ApiResponse<String> response = customerController.create(customer);

        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Email is required");
    }

    @Test
    public void testCreateCustomer_NullPhone() {
        customer.setPhone(null);

        ApiResponse<String> response = customerController.create(customer);

        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Phone is required");
    }

    @Test
    public void testCreateCustomer_InvalidEmail() {
        customer.setEmail("invalid-email");

        ApiResponse<String> response = customerController.create(customer);

        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Email is Invalid");
    }

    @Test
    public void testCreateCustomer_EmailExists() {
        when(customerRepository.existsByEmail(customer.getEmail())).thenReturn(true);

        ApiResponse<String> response = customerController.create(customer);

        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Email Exists");
    }

    @Test
    public void testGetAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        customers.add(customer);
        when(customerRepository.findAll()).thenReturn(customers);

        ApiResponse<List<Customer>> response = customerController.getAll();

        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("Here All Customers");
        assertThat(response.getData()).containsExactly(customer);
    }

    @Test
    public void testGetCustomerById_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        ApiResponse<Optional<Customer>> response = customerController.getById(1L);

        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("The Customer With The ID:1");
        assertThat(response.getData()).isEqualTo(Optional.of(customer));
    }

    @Test
    public void testGetCustomerById_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        ApiResponse<Optional<Customer>> response = customerController.getById(1L);

        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("The Customer With The ID:1");
        assertThat(response.getData()).isEqualTo(Optional.empty());
    }

    @Test
    public void testDeleteCustomer_Success() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));

        ApiResponse<Optional<Customer>> response = customerController.deleteCustomer(1L);

        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("Delete the customer with the ID:1");
        verify(customerRepository).delete(customer);
    }

    @Test
    public void testDeleteCustomer_NotFound() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        ApiResponse<Optional<Customer>> response = customerController.deleteCustomer(1L);

        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Customer with the ID:1");
    }
}