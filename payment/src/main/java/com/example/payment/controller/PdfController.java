package com.example.payment.controller;

import com.example.payment.Service.PdfService;
import com.example.payment.repository.InvoiceRepository;
import com.example.payment.util.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class PdfController {
    private final InvoiceRepository repository;
    private final PdfService pdfService;
    private LocalDate date;
    public PdfController(InvoiceRepository repository, PdfService pdfService) {
        this.repository = repository;
        this.pdfService = pdfService;
    }

    @GetMapping("/api/invoices/download")
    public ApiResponse<byte[]> downloadPdf() {
        byte[] pdfBytes = pdfService.generateInvoicePdf();
        LocalDate date = LocalDate.now();
      //  return new ApiResponse<>("test","test",repository.findByCreatedAtBetween(date.atStartOfDay(),date.plusDays(1).atStartOfDay()));
        return new ApiResponse<>("success", "Downloading invoices of today",pdfBytes);

    }
}

