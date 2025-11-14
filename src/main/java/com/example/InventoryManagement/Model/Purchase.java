package com.example.InventoryManagement.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String supplierName;

    private Integer quantity;

    private Double totalCost;

    private LocalDateTime purchaseDate;
    // ✅ Fix
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
