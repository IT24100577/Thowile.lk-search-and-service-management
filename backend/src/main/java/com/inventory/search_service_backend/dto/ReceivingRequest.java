package com.inventory.search_service_backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReceivingRequest {
    private Long purchaseOrderId;
    private Integer receivedQuantity;
    private LocalDate receivedDate;
}
