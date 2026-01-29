package com.example.payment.model;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID of the Invoice", example = "2")
    private Long  id;
    @Column(nullable = false)
    @Schema(description = "email or phone number of the customer", example = "admin@example.test,123456789")
    @NotNull
    private String customerReference;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "the status of the invoice", example = "PAID")
    @NotNull
    private InvoiceStatus status;
    @Column(nullable = false)
    @Schema(description = "the date when the invoice issued", example = "2025-12-28 17:44:43.864512")
    @NotNull
    private LocalDateTime issueDate;
    @Column(nullable = false)
    @Schema(description = "total Amount of the invoice", example = "100")
    @NotNull
    private BigDecimal totalAmount;
    @Schema(description = "the date when the invoice created", example = "2025-12-28 17:44:43.864512")
    private LocalDateTime createdAt;
    public enum InvoiceStatus {
        DRAFT, PAID, TERMINATED, VOID
    }

}
