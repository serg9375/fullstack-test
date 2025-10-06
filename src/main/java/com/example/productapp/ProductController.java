package com.example.productapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/products")
    public String loadProducts(Model model) {
        var products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }

    @PostMapping("/products")
    public String createProduct(@ModelAttribute Product product, Model model) {
        productRepository.save(product);
        var products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }
}
