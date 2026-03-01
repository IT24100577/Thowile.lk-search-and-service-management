package com.inventory.search_service_backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PurchaseOrderRequest {
    private Long alertId;
    private Long supplierId;
    private Integer orderQuantity;
    private LocalDate expectedDeliveryDate;
}
