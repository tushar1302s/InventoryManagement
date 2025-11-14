package com.example.InventoryManagement.Repo;

import com.example.InventoryManagement.Model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseRepo extends JpaRepository<Purchase ,Integer> {

    List<Purchase> findByProductId(int productId);


    @Query("SELECT SUM(p.totalCost) FROM Purchase p")
    Double getTotalPurchaseAmount();

}
