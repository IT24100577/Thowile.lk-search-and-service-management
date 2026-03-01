package com.inventory.search_service_backend.repository;

import com.inventory.search_service_backend.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    
    @Query("SELECT s FROM Supplier s JOIN SupplierItem si ON s.id = si.supplier.id " +
           "WHERE si.item.id = :itemId AND s.availabilityStatus = :status " +
           "ORDER BY s.rating DESC")
    List<Supplier> findEligibleSuppliersByItemId(@Param("itemId") Long itemId, @Param("status") String status);
}
