package com.example.payment.cache;

import com.example.payment.model.Invoice;
import com.example.payment.util.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@RedisHash("Invoice")
@Data

@NoArgsConstructor
public class InvoiceCache implements Serializable {

    @Id
    private Long id;
    private String request;
    private String response;

    public InvoiceCache(Long id, Invoice data, ApiResponse<Invoice> response) {
    }

    public InvoiceCache(Long id, Invoice data, Invoice data1) {
    }

//    public <T> InvoiceCache(Long id, String string, ApiResponse tApiResponse) {
//        this.id=id;
//        this.request=string;
//        this.response=tApiResponse;
//    }

    public InvoiceCache(Long id, String string, String string1) {
        this.id=id;
        this.request=string;
        this.response=string1;
    }
//    private String customerReference;
//    private String status;
//    private LocalDateTime issueDate;
//    private BigDecimal totalAmount;
//    private LocalDateTime createdAt;



}
