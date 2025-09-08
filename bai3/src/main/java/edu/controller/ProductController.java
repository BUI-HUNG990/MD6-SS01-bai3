package edu.controller;

import edu.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ProductController {

    private final List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(new Product(1L, "Laptop Dell XPS", 1200.50));
        products.add(new Product(2L, "Laptop HP Pavilion", 900.00));
        products.add(new Product(3L, "iPhone 14 Pro", 1500.00));
        products.add(new Product(4L, "Samsung Galaxy S23", 1300.00));
    }

    @GetMapping("/products/search")
    public List<Product> searchProducts(@RequestParam String keyword) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}

