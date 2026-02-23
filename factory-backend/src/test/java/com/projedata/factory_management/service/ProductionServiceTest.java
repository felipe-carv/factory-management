package com.projedata.factory_management.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.projedata.factory_management.model.*;
import com.projedata.factory_management.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

@ExtendWith(MockitoExtension.class)
public class ProductionServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private RawMaterialRepository rawMaterialRepository;

    @InjectMocks
    private ProductionService productionService;

    @Test
    public void shouldPrioritizeProductWithHigherPrice() {
        // Setup: One raw material (10 units available)
        RawMaterial wood = new RawMaterial();
        wood.setId(1L);
        wood.setName("Wood");
        wood.setStockQuantity(10.0);

        // Setup: Expensive product (needs 10 wood)
        Product chair = new Product();
        chair.setName("Luxury Chair");
        chair.setPrice(500.0);
        ProductComposition c1 = new ProductComposition();
        c1.setRawMaterial(wood);
        c1.setQuantity(10.0);
        chair.setComposition(List.of(c1));

        // Setup: Cheap product (needs 5 wood)
        Product stool = new Product();
        stool.setName("Simple Stool");
        stool.setPrice(50.0);
        ProductComposition c2 = new ProductComposition();
        c2.setRawMaterial(wood);
        c2.setQuantity(5.0);
        stool.setComposition(List.of(c2));

        when(rawMaterialRepository.findAll()).thenReturn(List.of(wood));
        when(productRepository.findAll()).thenReturn(Arrays.asList(chair, stool));

        // Execute logic
        Map<String, Integer> result = productionService.suggestProduction();

        // Verify: Should produce 1 Luxury Chair and 0 Stools (to maximize profit)
        assertEquals(1, result.get("Luxury Chair"));
        assertEquals(null, result.get("Simple Stool"));
    }
}