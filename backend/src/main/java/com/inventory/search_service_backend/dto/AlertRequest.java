package com.inventory.search_service_backend.dto;

import lombok.Data;

@Data
public class AlertRequest {
    private Long itemId;
    private Integer requiredQuantity;
    private Integer reorderLevel;
    private Integer currentQuantity;
}
