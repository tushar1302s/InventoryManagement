package com.example.InventoryManagement.Service;

import com.example.InventoryManagement.Model.Product;
import com.example.InventoryManagement.Model.Sale;
import com.example.InventoryManagement.Repo.ProductRepo;
import com.example.InventoryManagement.Repo.SalesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SalesRepo saleRepository;

    @Autowired
    private ProductRepo productRepository;

    // ✅ Create new sale and update stock
    @Transactional
    public Sale createSale(Sale sale) {
        // Fetch the product
        Product product = productRepository.findById(sale.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check stock availability
        if (product.getStockQty() < sale.getQuantity()) {
            throw new RuntimeException("Insufficient stock for product: " + product.getProduct_name());
        }

        // Calculate total amount
        double totalAmount = product.getSelling_price() * sale.getQuantity();
        sale.setTotAmount(totalAmount);
        sale.setProduct(product);

        // Update product stock (reduce)
        product.setStockQty(product.getStockQty() - sale.getQuantity());
        productRepository.save(product);

        // Save sale record
        return saleRepository.save(sale);
    }

    // ✅ Get all sales
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    // ✅ Get sales by product
    public List<Sale> getSalesByProduct(int productId) {
        return saleRepository.findByProductId(productId);
    }
}

