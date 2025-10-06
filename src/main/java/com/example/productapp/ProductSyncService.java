package com.example.productapp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.logging.Logger;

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

    @Scheduled(initialDelay = 0, fixedDelay = Long.MAX_VALUE)
    public void syncProducts() {
        try {
            logger.info("Fetching products from Famme API...");
            var response = restTemplate.getForObject(FAMME_API_URL, String.class);
            var json = objectMapper.readTree(response);
            var productsNode = json.get("products");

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

    private void saveProduct(JsonNode productNode) {
        var product = new Product();
        product.setShopifyId(productNode.get("id").asLong());
        product.setTitle(productNode.get("title").asText());

        // Set new fields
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
            var firstVariant = variantsNode.get(0);
            product.setPrice(new BigDecimal(firstVariant.get("price").asText()));

            var featuredImage = firstVariant.get("featured_image");
            if (featuredImage != null && !featuredImage.isNull()) {
                product.setImageUrl(featuredImage.get("src").asText());
            }

            var variants = new ArrayList<ProductVariant>();
            for (var variantNode : variantsNode) {
                var variant = new ProductVariant();
                variant.setTitle(variantNode.get("title").asText());
                variant.setPrice(new BigDecimal(variantNode.get("price").asText()));
                variant.setAvailable(variantNode.get("available").asBoolean());

                // Set compare_at_price if available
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
