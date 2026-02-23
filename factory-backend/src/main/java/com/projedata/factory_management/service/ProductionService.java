package com.projedata.factory_management.service;

import com.projedata.factory_management.model.Product;
import com.projedata.factory_management.model.ProductComposition;
import com.projedata.factory_management.repository.ProductRepository;
import com.projedata.factory_management.repository.RawMaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProductionService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RawMaterialRepository rawMaterialRepository;

    public Map<String, Integer> suggestProduction() {
        List<Product> products = productRepository.findAll();
        products.sort(Comparator.comparing(Product::getPrice).reversed());

        Map<Long, Double> tempStock = new HashMap<>();
        rawMaterialRepository.findAll().forEach(m -> tempStock.put(m.getId(), m.getStockQuantity()));

        Map<String, Integer> suggestion = new LinkedHashMap<>();

        for (Product product : products) {
            int count = 0;
            if (product.getComposition() != null) {
                while (canBuild(product, tempStock)) {
                    subtractStock(product, tempStock);
                    count++;
                }
            }
            if (count > 0) suggestion.put(product.getName(), count);
        }
        return suggestion;
    }

    private boolean canBuild(Product p, Map<Long, Double> stock) {
        for (ProductComposition comp : p.getComposition()) {
            if (comp.getRawMaterial() == null) return false;
            Double available = stock.getOrDefault(comp.getRawMaterial().getId(), 0.0);
            if (available < comp.getQuantity()) return false;
        }
        return true;
    }

    private void subtractStock(Product p, Map<Long, Double> stock) {
        for (ProductComposition comp : p.getComposition()) {
            Long id = comp.getRawMaterial().getId();
            stock.put(id, stock.get(id) - comp.getQuantity());
        }
    }
}