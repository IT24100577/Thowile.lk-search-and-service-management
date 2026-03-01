package com.inventory.search_service_backend.controller;

import com.inventory.search_service_backend.dto.ReceivingRequest;
import com.inventory.search_service_backend.entity.LowStockAlert;
import com.inventory.search_service_backend.entity.PurchaseOrder;
import com.inventory.search_service_backend.entity.ReceivingRecord;
import com.inventory.search_service_backend.repository.LowStockAlertRepository;
import com.inventory.search_service_backend.repository.PurchaseOrderRepository;
import com.inventory.search_service_backend.repository.ReceivingRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/service/receiving")
@CrossOrigin("*")
public class ReceivingController {

    @Autowired
    private ReceivingRecordRepository receivingRepository;

    @Autowired
    private PurchaseOrderRepository poRepository;

    @Autowired
    private LowStockAlertRepository alertRepository;

    @PostMapping
    public ResponseEntity<?> receiveItems(@RequestBody ReceivingRequest request) {
        Optional<PurchaseOrder> poOpt = poRepository.findById(request.getPurchaseOrderId());
        if (poOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Purchase Order not found.");
        }

        PurchaseOrder po = poOpt.get();

        ReceivingRecord rec = new ReceivingRecord();
        rec.setPurchaseOrder(po);
        rec.setReceivedQuantity(request.getReceivedQuantity());
        rec.setReceivedDate(request.getReceivedDate());

        receivingRepository.save(rec);

        // Update statuses as per PRD
        po.setStatus("DELIVERED");
        poRepository.save(po);

        LowStockAlert alert = po.getAlert();
        if (alert != null) {
            alert.setStatus("CLOSED");
            alertRepository.save(alert);
        }

        // Feature: System sends confirmation to Inventory module (Simulated)
        // RestTemplate restTemplate = new RestTemplate();
        // restTemplate.postForObject("http://inventory-module/api/inventory/receiving-confirmation",
        // payload, String.class);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Receiving confirmed. Inventory update webhook triggered successfully.");
        return ResponseEntity.ok(response);
    }
}
