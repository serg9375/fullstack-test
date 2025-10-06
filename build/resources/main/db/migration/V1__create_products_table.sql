CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    shopify_id BIGINT,
    title VARCHAR(500) NOT NULL,
    handle VARCHAR(500),
    body_html TEXT,
    vendor VARCHAR(255),
    product_type VARCHAR(255),
    published_at TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE product_variants (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES products(id) ON DELETE CASCADE,
    shopify_variant_id BIGINT,
    title VARCHAR(500),
    option1 VARCHAR(255),
    option2 VARCHAR(255),
    option3 VARCHAR(255),
    sku VARCHAR(255),
    price DECIMAL(10, 2),
    compare_at_price DECIMAL(10, 2),
    available BOOLEAN,
    position INTEGER,
    featured_image_url TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- Insert sample product
INSERT INTO products (shopify_id, title, handle, body_html, vendor, product_type, published_at, created_at, updated_at)
VALUES (
    9618447860060,
    'Relaxed Mesh T-Shirt',
    'relaxed-mesh-t-shirt',
    '<p>T-skjorte til trening i teknisk mesh som puster. Passformen er oversized og stoffet er elastisk og hurtigtørkende.</p>',
    'FAMME',
    'T-Shirt',
    '2025-09-26 10:30:54',
    '2024-10-02 08:47:19',
    '2025-10-06 22:22:08'
);

-- Insert sample variants
INSERT INTO product_variants (product_id, shopify_variant_id, title, option1, option2, sku, price, compare_at_price, available, position, featured_image_url, created_at, updated_at)
VALUES
    (1, 49467170226524, 'White / XS', 'White', 'XS', 'REMET-WH-XS', 199.00, 399.00, false, 2, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-white-5.jpg?v=1722331767', '2024-10-02 08:47:25', '2025-10-06 22:22:08'),
    (1, 49467170259292, 'White / S', 'White', 'S', 'REMET-WH-S', 199.00, 399.00, false, 3, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-white-5.jpg?v=1722331767', '2024-10-02 08:47:25', '2025-10-06 22:22:08'),
    (1, 49467170292060, 'White / M', 'White', 'M', 'REMET-WH-M', 199.00, 399.00, false, 4, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-white-5.jpg?v=1722331767', '2024-10-02 08:47:25', '2025-10-06 22:22:08'),
    (1, 49467170324828, 'White / L', 'White', 'L', 'REMET-WH-L', 199.00, 399.00, true, 5, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-white-5.jpg?v=1722331767', '2024-10-02 08:47:26', '2025-10-06 22:22:08'),
    (1, 49467170357596, 'White / XL', 'White', 'XL', 'REMET-WH-XL', 199.00, 399.00, true, 6, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-white-5.jpg?v=1722331767', '2024-10-02 08:47:26', '2025-10-06 22:22:08'),
    (1, 49467170390364, 'Black / XS', 'Black', 'XS', 'REMET-BK-XS', 199.00, 399.00, false, 7, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-black-4.jpg?v=1722331702', '2024-10-02 08:47:26', '2025-10-06 22:22:08'),
    (1, 49467170423132, 'Black / S', 'Black', 'S', 'REMET-BK-S', 199.00, 399.00, true, 8, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-black-4.jpg?v=1722331702', '2024-10-02 08:47:26', '2025-10-06 22:22:08'),
    (1, 49467170455900, 'Black / M', 'Black', 'M', 'REMET-BK-M', 199.00, 399.00, true, 9, 'https://cdn.shopify.com/s/files/1/0076/6033/9297/files/relaxed-mesh-t-shirt-black-4.jpg?v=1722331702', '2024-10-02 08:47:26', '2025-10-06 22:22:08');
