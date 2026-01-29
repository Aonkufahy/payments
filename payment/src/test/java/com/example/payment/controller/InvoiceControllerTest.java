package com.example.payment.controller;

import com.example.payment.model.Invoice;
import com.example.payment.repository.InvoiceRepository;
import com.example.payment.util.ApiResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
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

import static org.mockito.Mockito.*;

class InvoiceControllerTest {

    @InjectMocks
    private InvoiceController invoiceController;

    @Mock
    private InvoiceRepository invoiceRepository;

    private Invoice invoice;

    @BeforeEach
    public void setUp() {

        MockitoAnnotations.openMocks(this);


        invoice = new Invoice();
        invoice.setId(1L);
        invoice.setCustomerReference("Cust123");
        invoice.setCreatedAt(LocalDateTime.now());
    }

    @Test
    public void testCreateInvoice_Success() throws JsonProcessingException {

        ApiResponse<Invoice> response = invoiceController.create(invoice);


        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("Invoice Created Successfully");


        ArgumentCaptor<Invoice> invoiceCaptor = ArgumentCaptor.forClass(Invoice.class);
        verify(invoiceRepository).save(invoiceCaptor.capture());
        assertThat(invoiceCaptor.getValue().getCustomerReference()).isEqualTo(invoice.getCustomerReference());
    }

    @Test
    public void testCreateInvoice_NullCustomerReference() throws JsonProcessingException {
        invoice.setCustomerReference(null);


        ApiResponse<Invoice> response = invoiceController.create(invoice);


        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Customer reference is required");
    }

    @Test
    public void testGetInvoices_AllInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        invoices.add(invoice);
        when(invoiceRepository.findAll()).thenReturn(invoices);


        ApiResponse<List<Invoice>> response = invoiceController.getInvoices(null);


        assertThat(response.getStatus()).isEqualTo("Success");
        assertThat(response.getMessage()).isEqualTo("Here All Invoices");
        assertThat(response.getData()).containsExactly(invoice);
    }


    @Test
    public void testGetInvoices_ByStatus_NotFound() {

        Invoice.InvoiceStatus status = Invoice.InvoiceStatus.PAID;
        when(invoiceRepository.existsByStatus(status)).thenReturn(false);


        ApiResponse<List<Invoice>> response = invoiceController.getInvoices(status);


        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("The Invoices with Status:" + status + " Doesn't Exist ,Only Invoices With these Status exist");
    }



    @Test
    public void testGetInvoiceById_NotFound() {
        when(invoiceRepository.findById(1L)).thenReturn(Optional.empty());


        ApiResponse<Optional<Invoice>> response = invoiceController.getById(1L);


        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Invoice with ID:1 not found");
    }



    @Test
    public void testDeleteInvoice_NotFound() {
        when(invoiceRepository.findById(1L)).thenReturn(Optional.empty());


        ApiResponse<Optional<Invoice>> response = invoiceController.deleteInvoice(1L);


        assertThat(response.getStatus()).isEqualTo("Failed");
        assertThat(response.getMessage()).isEqualTo("Invoice with ID:1 not found");
    }
}
