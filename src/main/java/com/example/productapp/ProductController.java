package com.example.productapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Controller handling product-related web requests.
 * Provides endpoints for viewing and creating products using Thymeleaf templates with HTMX.
 */
@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Renders the home page.
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * Loads and displays all products.
     * Used both for initial page load and HTMX partial updates.
     */
    @GetMapping("/products")
    public String loadProducts(Model model) {
        var products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }

    /**
     * Creates a new product and returns the updated product list.
     * Handles HTMX form submission and returns partial HTML for dynamic update.
     */
    @PostMapping("/products")
    public String createProduct(@ModelAttribute Product product, Model model) {
        productRepository.save(product);
        var products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }
}
