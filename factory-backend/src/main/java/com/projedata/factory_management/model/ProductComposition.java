package com.projedata.factory_management.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProductComposition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private RawMaterial rawMaterial;

    private Double quantity;
}