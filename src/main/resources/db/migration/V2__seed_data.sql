-- Seed categories
INSERT INTO categories (name, description) VALUES
('Electronics', 'Electronic devices'),
('Clothing', 'Apparel and garments'),
('Books', 'Books and stationery');

-- Seed users
INSERT INTO users (email, password, name, role, created_at, updated_at) VALUES
('admin@shop.com', 'admin123', 'Admin User', 'ADMIN', NOW(), NOW()),
('user@shop.com', 'user123', 'Normal User', 'CUSTOMER', NOW(), NOW());

-- Seed products
INSERT INTO products (name, description, price, stock, category_id) VALUES
('iPhone 15', 'Apple smartphone', 120000, 10, 1),
('T-Shirt', 'Cotton t-shirt', 500, 50, 2),
('Java Book', 'Learn Java programming', 800, 30, 3);