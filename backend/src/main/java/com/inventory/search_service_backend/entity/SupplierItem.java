package com.inventory.search_service_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "supplier_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;
}
