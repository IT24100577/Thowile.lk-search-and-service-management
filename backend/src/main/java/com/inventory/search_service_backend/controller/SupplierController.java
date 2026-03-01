package com.inventory.search_service_backend.controller;

import com.inventory.search_service_backend.entity.Supplier;
import com.inventory.search_service_backend.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service/suppliers")
@CrossOrigin("*")
public class SupplierController {

    @Autowired
    private SupplierRepository supplierRepository;

    @GetMapping("/eligible")
    public ResponseEntity<List<Supplier>> getEligibleSuppliers(
            @RequestParam Long itemId,
            @RequestParam(required = false) Integer requiredQty) {

        // The PRD mentions: filter out where availability != 'AVAILABLE' and sorted by
        // 'rating' descending
        List<Supplier> suppliers = supplierRepository.findEligibleSuppliersByItemId(itemId, "AVAILABLE");

        return ResponseEntity.ok(suppliers);
    }
}
