package com.example.InventoryManagement.Controller;

import com.example.InventoryManagement.Model.Purchase;
import com.example.InventoryManagement.Service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    // ✅ Add a new purchase (and update stock automatically)
    @PostMapping
    public ResponseEntity<Purchase> createPurchase(@RequestBody Purchase purchase) {
        Purchase savedPurchase = purchaseService.createPurchase(purchase);
        return ResponseEntity.ok(savedPurchase);
    }

    // ✅ Get all purchases
    @GetMapping
    public ResponseEntity<List<Purchase>> getAllPurchases() {
        return ResponseEntity.ok(purchaseService.getAllPurchases());
    }

    // ✅ Get purchases by product ID
    @GetMapping("/byProduct/{productId}")
    public ResponseEntity<List<Purchase>> getPurchasesByProduct(@PathVariable int productId) {
        return ResponseEntity.ok(purchaseService.getPurchasesByProduct(productId));
    }
}

