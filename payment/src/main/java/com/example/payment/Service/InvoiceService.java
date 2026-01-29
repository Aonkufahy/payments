package com.example.payment.Service;

import com.example.payment.model.Invoice;
import com.example.payment.controller.InvoiceController;
import com.example.payment.repository.CustomerRepository;
import com.example.payment.repository.InvoiceRepository;
import com.example.payment.util.ApiResponse;

import com.example.payment.util.InvoiceValues;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.example.payment.repository.InvoiceCacheRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class InvoiceService {
    @Autowired
    private InvoiceRepository repository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private InvoiceCacheRepository invoiceCacheRepository;
    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    private static final Logger log =
            LoggerFactory.getLogger(InvoiceController.class);

    public ApiResponse<Invoice> create(Invoice invoice) throws JsonProcessingException {
        log.info("Creating invoice ");

        if (invoice.getCustomerReference() == null) {
            log.info("Customer reference is null ");
            return new ApiResponse<>("Failed", "Customer reference is required", invoice);

        }else if (invoice.getTotalAmount() == null) {
            log.info("Total Amount is null ");
            return new ApiResponse<>("Failed", "Total Amount is required", invoice);
        }else if (invoice.getIssueDate() == null) {
            log.info("Issue Date is null ");
            return new ApiResponse<>("Failed", "Issue Date is required", invoice);
        }else if (invoice.getStatus() == null) {
            log.info("Invoice Status is null ");
            return new ApiResponse<>("Failed", "Invoice Date is required", invoice);
        }

        else if (customerRepository.existsByPhone(invoice.getCustomerReference())) {

            log.info("invoice created");

            invoice.setCreatedAt(LocalDateTime.now());


            Invoice savedInvoice = repository.save(invoice);

           // saveInvoiceToRedis(savedInvoice);

            ApiResponse<Invoice> response= new ApiResponse<>("Success", "Invoice Created Successfully", savedInvoice);

            saveRequestAndResponse(savedInvoice.getId(), invoice, response,invoice.getCreatedAt());
            return response;
        }else if (customerRepository.existsByEmail(invoice.getCustomerReference())) {

            log.info("invoice created");
            invoice.setCreatedAt(LocalDateTime.now());
            Invoice savedInvoice = repository.save(invoice);
            saveInvoiceToRedis(savedInvoice);
            return new ApiResponse<>("Success", "Invoice Created Successfully", savedInvoice);
        }
        else {
            log.info("Customer not found");
            return new ApiResponse<>("Failed", "Customer reference Doesn't match", invoice);
        }
    }

    private void saveInvoiceToRedis(Invoice invoice) {

        try {
            String json = objectMapper.writeValueAsString(invoice);
            String key = "Invoice:" + invoice.getId();

            redisTemplate.opsForValue().set(key, json);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to save invoice to Redis", e);
        }
    }
    private void saveRequestAndResponse(
            Long invoiceId,
            Invoice request,
            ApiResponse<?> response,LocalDateTime localDateTime) {

        try {
            String requestJson = objectMapper.writeValueAsString(request);
            String responseJson = objectMapper.writeValueAsString(response);
            String createdAtJson = objectMapper.writeValueAsString(localDateTime);

            String key = "Invoice:" + invoiceId;

            redisTemplate.opsForHash().put(key, "request", requestJson);
            redisTemplate.opsForHash().put(key, "response", responseJson);
            redisTemplate.opsForHash().put(key, "createdAt", createdAtJson);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }







    public ApiResponse<List<Invoice>> getInvoices( Invoice.InvoiceStatus status) {
        if (status == null) {
            log.info("Finding all invoices");
            return new ApiResponse<>("Success", "Here All Invoices", repository.findAll());

        }
        log.info("Finding invoices with status={}", status);
        if (repository.existsByStatus(status)) {
            return new ApiResponse<>("Success", "The Invoices with Status", repository.findByStatus(status));
        }else{
            return new ApiResponse<>("Failed", "The Invoices with Status:"+status+" Doesn't Exist ,Only Invoices With these Status exist", repository.findAll());
        }

    }

    public
    ApiResponse
            <Optional<Invoice>> getById( Long id) {
        log.info("getting Invoice with id " + id);
        if (repository.existsById(id)) {
            return new ApiResponse<>("Success", "The Invoice with ID:" + id, repository.findById(id));
        } else {
            return new ApiResponse<>("Failed", "Invoice with ID:" + id + " not found", Optional.empty());
        }
    }





    public ApiResponse<Optional<Invoice>> deleteInvoice( Long id) {
        log.info("deleting invoice with id " + id);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return new ApiResponse<>("Success", "The Invoice with ID:" + id + "Deleted Successfully", repository.findById(id));
        }else{
            return new ApiResponse<>("Failed", "Invoice with ID:" + id + " not found", Optional.empty());
        }

    }
}
