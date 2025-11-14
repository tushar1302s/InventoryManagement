package com.example.InventoryManagement.Controller;

import com.example.InventoryManagement.Model.Sale;
import com.example.InventoryManagement.Service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    // ✅ Record a new sale (updates stock)
    @PostMapping
    public ResponseEntity<Sale> createSale(@RequestBody Sale sale) {
        Sale savedSale = saleService.createSale(sale);
        return ResponseEntity.ok(savedSale);
    }

    // ✅ Get all sales
    @GetMapping
    public ResponseEntity<List<Sale>> getAllSales() {
        return ResponseEntity.ok(saleService.getAllSales());
    }

    // ✅ Get sales by product ID
    @GetMapping("/byProduct/{productId}")
    public ResponseEntity<List<Sale>> getSalesByProduct(@PathVariable int productId) {
        return ResponseEntity.ok(saleService.getSalesByProduct(productId));
    }
}
