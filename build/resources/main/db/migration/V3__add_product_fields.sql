-- Add missing fields to products table
ALTER TABLE products
    ADD COLUMN vendor VARCHAR(255),
    ADD COLUMN body_html TEXT,
    ADD COLUMN product_type VARCHAR(255);

-- Add missing field to product_variants table
ALTER TABLE product_variants
    ADD COLUMN compare_at_price DECIMAL(10, 2);
