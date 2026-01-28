-- Index for searching products by name
CREATE INDEX idx_products_name
ON products(name);

-- Index for filtering products by category
CREATE INDEX idx_products_category
ON products(category_id);

-- Index for finding orders by user
CREATE INDEX idx_orders_user
ON orders(user_id);

-- Index for order date sorting
CREATE INDEX idx_orders_created_at
ON orders(created_at);

-- Index for joining order items with orders
CREATE INDEX idx_order_items_order
ON order_items(order_id);

-- Index for joining order items with products
CREATE INDEX idx_order_items_product
ON order_items(product_id);

-- Index for payments lookup by order
CREATE INDEX idx_payments_order
ON payments(order_id);

-- Index for users lookup by email (login)
CREATE INDEX idx_users_email
ON users(email);