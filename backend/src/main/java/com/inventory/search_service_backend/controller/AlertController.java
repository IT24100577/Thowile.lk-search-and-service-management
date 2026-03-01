package com.inventory.search_service_backend.controller;

import com.inventory.search_service_backend.dto.AlertRequest;
import com.inventory.search_service_backend.entity.LowStockAlert;
import com.inventory.search_service_backend.repository.LowStockAlertRepository;
import com.inventory.search_service_backend.repository.ItemRepository;
import com.inventory.search_service_backend.entity.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/service/alerts")
@CrossOrigin("*")
public class AlertController {

    @Autowired
    private LowStockAlertRepository alertRepository;

    @Autowired
    private ItemRepository itemRepository;

    @PostMapping
    public ResponseEntity<?> createAlert(@RequestBody AlertRequest request) {
        Optional<Item> itemOptional = itemRepository.findById(request.getItemId());
        if (!itemOptional.isPresent()) {
            return ResponseEntity.badRequest().body("Item not found");
        }

        LowStockAlert alert = new LowStockAlert();
        alert.setItem(itemOptional.get());
        alert.setRequiredQuantity(request.getRequiredQuantity());
        alert.setAlertDate(LocalDateTime.now());
        alert.setStatus("NEW");

        LowStockAlert saved = alertRepository.save(alert);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<LowStockAlert>> getAlerts(@RequestParam(required = false) String status) {
        if (status != null && !status.isEmpty()) {
            return ResponseEntity.ok(alertRepository.findByStatus(status));
        }
        return ResponseEntity.ok(alertRepository.findAll());
    }
}
