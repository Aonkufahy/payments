package com.example.payment.controller;

import com.example.payment.model.Invoice;
import com.example.payment.Service.InvoiceService;
import com.example.payment.util.ApiResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/invoices")
@Tag(name = "Invoice API", description = "Manage invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
       this.invoiceService = invoiceService;
   }

    @Operation(summary = "Create a new invoice")
    @PostMapping
    public ApiResponse<Invoice> create(@RequestBody Invoice invoice) throws JsonProcessingException {
        return invoiceService.create(invoice);
    }

    @Operation(summary = "Get invoices (optionally filter by status)")
    @GetMapping
    public
    ApiResponse<List<Invoice>> getInvoices(@RequestParam(required = false) Invoice.InvoiceStatus status) {
       return  invoiceService.getInvoices(status);

    }
    @Operation(summary = "Get invoice by ID")
    @GetMapping("/{id}")
    public ApiResponse<Optional<Invoice>> getById(@PathVariable Long id) {
        return invoiceService.getById(id);
    }

    @Operation(summary = "Delete invoice by ID")
    @DeleteMapping("/{id}")
    public ApiResponse<Optional<Invoice>> deleteInvoice(@PathVariable Long id) {
       return invoiceService.deleteInvoice(id);

    }

}

