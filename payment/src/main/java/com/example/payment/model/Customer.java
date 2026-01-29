package com.example.payment.model;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor

@Schema(name = "Customer", description = "Customer entity")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique ID of the customer", example = "1")
    private Long  id;
    @Column(nullable = false)
    @Schema(description = "Full name of the customer", example = "John Doe")
    @NotNull
    private String name;
    @Column(nullable = false)
    @Schema(description = "Email address", example = "john.doe@example.com")
    @NotNull
    private String email;
    @Column(nullable = false)
    @Schema(description = "Phone", example = "123456789")
    @NotNull
    private String phone;
    @Schema(description = "Created At", example = "2025-12-31 17:44:43.864512")
    private LocalDateTime createdAt;

}
