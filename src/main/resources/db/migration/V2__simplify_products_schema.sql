-- Drop existing tables
DROP TABLE IF EXISTS product_variants CASCADE;
DROP TABLE IF EXISTS products CASCADE;

-- Recreate products table with simplified schema
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    shopify_id BIGINT UNIQUE,
    title VARCHAR(500) NOT NULL,
    price DECIMAL(10, 2),
    image_url TEXT
);

-- Recreate product_variants table with simplified schema
CREATE TABLE product_variants (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    title VARCHAR(500),
    price DECIMAL(10, 2),
    available BOOLEAN
);
