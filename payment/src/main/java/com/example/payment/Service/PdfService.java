package com.example.payment.Service;
import com.example.payment.model.Customer;
import com.example.payment.model.Invoice;
import com.example.payment.repository.CustomerRepository;
import com.example.payment.repository.InvoiceRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;

@Service
public class PdfService {

    private final InvoiceRepository repository;
    private final CustomerRepository customerRepository;
   // private final Customer customer;

    public PdfService(InvoiceRepository repository, CustomerRepository customerRepository) {
        this.repository = repository;
        this.customerRepository = customerRepository;

      //  this.customer = customer;
    }

    public byte[] generateInvoicePdf() {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);

        try {
            PdfWriter.getInstance(document, out);
            document.open();


            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Today's Invoices", titleFont);
            title.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);


            LocalDate today = LocalDate.now();

            List<Invoice> invoices =
                    repository.findByCreatedAtBetween(
                            today.atStartOfDay(),
                            today.plusDays(1).atStartOfDay()
                    );

           // System.out.println(invoices);
            if (invoices.isEmpty()) {
                document.add(new Paragraph("No invoices found for today."));
            }


            for (Invoice invoice : invoices) {

                Customer customer;

                if (customerRepository.existsByPhone(invoice.getCustomerReference())) {
                    customer = customerRepository.findByPhone(invoice.getCustomerReference());
                } else {
                    customer = customerRepository.findByEmail(invoice.getCustomerReference());
                }

                document.add(new Paragraph("Company Name: " + customer.getName()));
                document.add(new Paragraph("Invoice ID: " + invoice.getId()));
                document.add(new Paragraph("Customer Ref: " + invoice.getCustomerReference()));
                document.add(new Paragraph("Status: " + invoice.getStatus()));
                document.add(new Paragraph("Total Amount: " + invoice.getTotalAmount()));
                document.add(new Paragraph("Created At: " + invoice.getCreatedAt()));
                document.add(Chunk.NEWLINE);
            }


            document.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return out.toByteArray();
    }
}
