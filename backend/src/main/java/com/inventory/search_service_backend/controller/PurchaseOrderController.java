package com.inventory.search_service_backend.controller;

import com.inventory.search_service_backend.dto.PurchaseOrderRequest;
import com.inventory.search_service_backend.entity.LowStockAlert;
import com.inventory.search_service_backend.entity.PurchaseOrder;
import com.inventory.search_service_backend.entity.Supplier;
import com.inventory.search_service_backend.repository.LowStockAlertRepository;
import com.inventory.search_service_backend.repository.PurchaseOrderRepository;
import com.inventory.search_service_backend.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/service/purchase-orders")
@CrossOrigin("*")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderRepository poRepository;

    @Autowired
    private LowStockAlertRepository alertRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @PostMapping
    public ResponseEntity<?> createPurchaseOrder(@RequestBody PurchaseOrderRequest request) {
        if (request.getOrderQuantity() == null || request.getOrderQuantity() <= 0) {
            return ResponseEntity.badRequest().body("Quantity must be a positive number.");
        }

        Optional<LowStockAlert> alertOpt = alertRepository.findById(request.getAlertId());
        Optional<Supplier> supplierOpt = supplierRepository.findById(request.getSupplierId());

        if (alertOpt.isEmpty() || supplierOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Alert or Supplier not found.");
        }

        LowStockAlert alert = alertOpt.get();
        Supplier supplier = supplierOpt.get();

        PurchaseOrder po = new PurchaseOrder();
        po.setAlert(alert);
        po.setSupplier(supplier);
        po.setOrderQuantity(request.getOrderQuantity());
        po.setExpectedDeliveryDate(request.getExpectedDeliveryDate());
        po.setCreatedAt(LocalDateTime.now());
        po.setStatus("SENT"); // Base PRD flow: CREATED -> SENT

        PurchaseOrder savedPo = poRepository.save(po);

        // Update alert status according to PRD
        alert.setStatus("ORDERED");
        alertRepository.save(alert);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPurchaseOrder(@PathVariable Long id) {
        Optional<PurchaseOrder> poOptional = poRepository.findById(id);
        return poOptional.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
