package com.inventory.search_service_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "current_quantity")
    private Integer currentQuantity;

    @Column(name = "reorder_level")
    private Integer reorderLevel;
}
