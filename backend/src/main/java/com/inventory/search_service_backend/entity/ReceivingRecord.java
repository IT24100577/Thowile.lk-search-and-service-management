package com.inventory.search_service_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "receiving_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReceivingRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "purchase_order_id")
    private PurchaseOrder purchaseOrder;

    @Column(name = "received_quantity")
    private Integer receivedQuantity;

    @Column(name = "received_date")
    private LocalDate receivedDate;
}
