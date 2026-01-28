-- Category hierarchy
INSERT INTO categories (id, name, description, parent_category_id, created_at, updated_at)
VALUES
(10, 'Mobiles', 'Smartphones category', 1, NOW(), NOW()),
(11, 'Laptops', 'Laptop devices', 1, NOW(), NOW());

-- Extra products
INSERT INTO products (name, description, price, stock, category_id, image_url, is_active, created_at, updated_at)
VALUES
('Samsung Galaxy S24', 'Android smartphone', 80000, 15, 10, NULL, TRUE, NOW(), NOW()),
('Dell XPS 15', 'High performance laptop', 150000, 5, 11, NULL, TRUE, NOW(), NOW());

-- Sample order for existing user (id = 2 from V2)
INSERT INTO orders (order_number, user_id, total_amount, status, shipping_address, created_at, updated_at)
VALUES
('ORD-DEMO-001', 2, 160000, 'CONFIRMED', '221B Baker Street', NOW(), NOW());

-- Order items
INSERT INTO order_items (order_id, product_id, quantity, price)
VALUES
(1, 1, 1, 120000),
(1, 2, 2, 20000);

-- Payment for the order
INSERT INTO payments (order_id, amount, method, status, transaction_id, created_at, updated_at)
VALUES
(1, 160000, 'CARD', 'SUCCESS', 'TXN-DEMO-123', NOW(), NOW());