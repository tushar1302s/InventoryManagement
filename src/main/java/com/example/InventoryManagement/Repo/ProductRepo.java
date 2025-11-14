package com.example.InventoryManagement.Repo;

import com.example.InventoryManagement.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product ,Integer> {

    @Query("SELECT p FROM Product p WHERE p.stockQty <= 10")
    List<Product> findLowQtyProducts();
}
