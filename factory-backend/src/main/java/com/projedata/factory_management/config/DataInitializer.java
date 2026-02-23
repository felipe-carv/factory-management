package com.projedata.factory_management.config;

import com.projedata.factory_management.model.*;
import com.projedata.factory_management.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(RawMaterialRepository rawRepo, ProductRepository prodRepo) {
        return args -> {
            RawMaterial steel = new RawMaterial();
            steel.setName("Steel");
            steel.setStockQuantity(100.0);
            rawRepo.save(steel);

            RawMaterial plastic = new RawMaterial();
            plastic.setName("Plastic");
            plastic.setStockQuantity(50.0);
            rawRepo.save(plastic);

            Product shaft = new Product();
            shaft.setName("Industrial Shaft");
            shaft.setPrice(200.0);

            ProductComposition comp1 = new ProductComposition();
            comp1.setRawMaterial(steel);
            comp1.setQuantity(10.0);

            ProductComposition comp2 = new ProductComposition();
            comp2.setRawMaterial(plastic);
            comp2.setQuantity(5.0);

            shaft.setComposition(List.of(comp1, comp2));
            prodRepo.save(shaft);
            
            System.out.println(">>> Sample data loaded successfully!");
        };
    }
}