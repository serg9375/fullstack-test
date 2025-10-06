package com.example.productapp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.logging.Logger;

/**
 * Service responsible for synchronizing products from the Famme Shopify API.
 * Runs once at application startup to fetch and store products with their variants.
 */
@Service
public class ProductSyncService {

    private static final Logger logger = Logger.getLogger(ProductSyncService.class.getName());
    private static final String FAMME_API_URL = "https://famme.no/products.json?limit=50";

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ProductSyncService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Synchronizes products from Famme API.
     * Scheduled to run once at startup (initialDelay=0) and never again (fixedDelay=MAX_VALUE).
     */
    @Scheduled(initialDelay = 0, fixedDelay = Long.MAX_VALUE)
    public void syncProducts() {
        try {
            logger.info("Fetching products from Famme API...");
            var response = restTemplate.getForObject(FAMME_API_URL, String.class);
            var jsonRoot = objectMapper.readTree(response);
            var productsNode = jsonRoot.get("products");

            if (productsNode != null && productsNode.isArray()) {
                logger.info("Found " + productsNode.size() + " products to sync");

                for (var productNode : productsNode) {
                    saveProduct(productNode);
                }

                logger.info("Product sync completed successfully");
            }
        } catch (Exception e) {
            logger.severe("Error syncing products: " + e.getMessage());
        }
    }

    /**
     * Parses and saves a product from JSON data, including all its variants.
     */
    private void saveProduct(JsonNode productNode) {
        var product = new Product();
        product.setShopifyId(productNode.get("id").asLong());
        product.setTitle(productNode.get("title").asText());

        // Set optional product metadata
        if (productNode.has("vendor") && !productNode.get("vendor").isNull()) {
            product.setVendor(productNode.get("vendor").asText());
        }
        if (productNode.has("body_html") && !productNode.get("body_html").isNull()) {
            product.setBodyHtml(productNode.get("body_html").asText());
        }
        if (productNode.has("product_type") && !productNode.get("product_type").isNull()) {
            product.setProductType(productNode.get("product_type").asText());
        }

        var variantsNode = productNode.get("variants");
        if (variantsNode != null && variantsNode.isArray() && !variantsNode.isEmpty()) {
            // Set product price from first variant
            var firstVariant = variantsNode.get(0);
            product.setPrice(new BigDecimal(firstVariant.get("price").asText()));

            // Set product image from first variant's featured image
            var featuredImage = firstVariant.get("featured_image");
            if (featuredImage != null && !featuredImage.isNull()) {
                product.setImageUrl(featuredImage.get("src").asText());
            }

            // Parse all variants
            var variants = new ArrayList<ProductVariant>();
            for (var variantNode : variantsNode) {
                var variant = new ProductVariant();
                variant.setTitle(variantNode.get("title").asText());
                variant.setPrice(new BigDecimal(variantNode.get("price").asText()));
                variant.setAvailable(variantNode.get("available").asBoolean());

                // Set compare-at price if available (used for showing discounts)
                if (variantNode.has("compare_at_price") && !variantNode.get("compare_at_price").isNull()) {
                    variant.setCompareAtPrice(new BigDecimal(variantNode.get("compare_at_price").asText()));
                }

                variant.setProduct(product);
                variants.add(variant);
            }
            product.setVariants(variants);
        }

        productRepository.save(product);
    }
}
