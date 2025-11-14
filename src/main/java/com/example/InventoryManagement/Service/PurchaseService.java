package com.example.InventoryManagement.Service;


import com.example.InventoryManagement.Model.Product;
import com.example.InventoryManagement.Model.Purchase;
import com.example.InventoryManagement.Repo.ProductRepo;
import com.example.InventoryManagement.Repo.PurchaseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepo purchaseRepository;

    @Autowired
    private ProductRepo productRepository;

    // ✅ Create purchase and update product stock
    @Transactional
    public Purchase createPurchase(Purchase purchase) {
        // Fetch product from DB
        Product product = productRepository.findById(purchase.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Calculate total cost
        double totalCost = product.getPurchase_price() * purchase.getQuantity();
        purchase.setTotalCost(totalCost);
        purchase.setProduct(product);

        // Update product stock
        product.setStockQty(product.getStockQty() + purchase.getQuantity());
        productRepository.save(product);

        return purchaseRepository.save(purchase);
    }

    // ✅ Get all purchases
    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    // ✅ Get purchases by product
    public List<Purchase> getPurchasesByProduct(int productId) {
        return purchaseRepository.findByProductId(productId);
    }
}
