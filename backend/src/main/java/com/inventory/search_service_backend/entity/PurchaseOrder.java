package com.inventory.search_service_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "purchase_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "alert_id")
    private LowStockAlert alert;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @Column(name = "expected_delivery_date")
    private LocalDate expectedDeliveryDate;

    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "order_quantity")
    private Integer orderQuantity;
}
