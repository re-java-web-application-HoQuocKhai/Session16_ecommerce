CREATE DATABASE IF NOT EXISTS ecommerce;
USE ecommerce;

-- =============================================
-- CREATE TABLES
-- =============================================

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255),
    email VARCHAR(255),
    phone VARCHAR(50),
    address VARCHAR(255),
    password VARCHAR(255),
    role VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    description TEXT,
    price DECIMAL(19,2),
    stock_quantity INT,
    image_url VARCHAR(500),
    created_date DATETIME,
    category_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    order_date DATETIME,
    total_amount DECIMAL(19,2),
    status VARCHAR(20),
    shipping_name VARCHAR(255),
    shipping_phone VARCHAR(50),
    shipping_address VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS order_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    product_id BIGINT,
    quantity INT,
    unit_price DECIMAL(19,2),
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- =============================================
-- INSERT DATA
-- =============================================

-- Users
INSERT INTO users (id, full_name, email, phone, address, password, role) VALUES
(1, 'Nguyễn Văn Admin', 'admin@gmail.com', '0901234567', '123 Nguyễn Huệ, Q.1, TP.HCM', '123456', 'ADMIN'),
(2, 'Trần Thị Lan', 'lan.tran@gmail.com', '0912345678', '45 Lê Lợi, Q.1, TP.HCM', '123456', 'CUSTOMER'),
(3, 'Phạm Minh Tuấn', 'tuan.pham@gmail.com', '0923456789', '78 Hai Bà Trưng, Q.3, TP.HCM', '123456', 'CUSTOMER'),
(4, 'Lê Hoàng Mai', 'mai.le@gmail.com', '0934567890', '200 Cách Mạng Tháng 8, Q.10, TP.HCM', '123456', 'CUSTOMER'),
(5, 'Võ Thanh Hùng', 'hung.vo@gmail.com', '0945678901', '56 Điện Biên Phủ, Q.Bình Thạnh, TP.HCM', '123456', 'CUSTOMER');

-- Categories
INSERT INTO categories (id, name, description) VALUES
(1, 'Điện thoại', 'Điện thoại di động các hãng'),
(2, 'Laptop', 'Máy tính xách tay'),
(3, 'Phụ kiện', 'Phụ kiện điện tử: tai nghe, sạc, ốp lưng...'),
(4, 'Tablet', 'Máy tính bảng'),
(5, 'Đồng hồ thông minh', 'Smartwatch các hãng');

-- Products
INSERT INTO products (id, name, description, price, stock_quantity, image_url, created_date, category_id) VALUES
(1,  'iPhone 15 Pro Max',       'iPhone 15 Pro Max 256GB, chip A17 Pro, camera 48MP',                  32990000, 25, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/i/p/iphone-15-pro-max_3.png', NOW(), 1),
(2,  'Samsung Galaxy S24 Ultra', 'Samsung Galaxy S24 Ultra 256GB, chip Snapdragon 8 Gen 3, S-Pen',     30990000, 30, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/s/a/samsung-galaxy-s24-ultra.png', NOW(), 1),
(3,  'Xiaomi 14',               'Xiaomi 14 12GB/256GB, camera Leica, chip Snapdragon 8 Gen 3',         16990000, 40, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/x/i/xiaomi-14_1__2.png', NOW(), 1),
(4,  'OPPO Find X7 Ultra',      'OPPO Find X7 Ultra 16GB/256GB, camera Hasselblad',                    23990000, 15, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/o/p/oppo-find-x7-ultra.png', NOW(), 1),
(5,  'MacBook Air M3',          'MacBook Air 15 inch M3 2024, 8GB RAM, 256GB SSD',                     32990000, 20, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/m/a/macbook-air-15-m3-2024.png', NOW(), 2),
(6,  'Dell XPS 14',             'Dell XPS 14 2024, Intel Core Ultra 7, 16GB RAM, 512GB SSD',           38990000, 12, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/d/e/dell-xps-14-9440.png', NOW(), 2),
(7,  'Asus ROG Strix G16',      'Asus ROG Strix G16, Intel i9-14900HX, RTX 4060, 16GB RAM',           39990000, 10, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/a/s/asus-rog-strix-g16-g614jv.png', NOW(), 2),
(8,  'Lenovo ThinkPad X1 Carbon','Lenovo ThinkPad X1 Carbon Gen 12, Intel Core Ultra 7, 16GB',         35990000, 8,  'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/l/e/lenovo-thinkpad-x1-carbon-gen-11.png', NOW(), 2),
(9,  'AirPods Pro 2',           'Apple AirPods Pro 2 USB-C, chống ồn chủ động, Adaptive Audio',        6490000,  50, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/a/i/airpods-pro-2-usb-c_1__1.png', NOW(), 3),
(10, 'Samsung Galaxy Buds FE',  'Samsung Galaxy Buds FE, chống ồn ANC, pin 30 giờ',                    2490000,  60, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/s/a/samsung-galaxy-buds-fe_4_.png', NOW(), 3),
(11, 'Sạc Apple 20W USB-C',     'Củ sạc Apple 20W USB-C chính hãng',                                   590000, 100, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/a/d/adapter-sac-apple-20w-usb-c-mhje3za-a.png', NOW(), 3),
(12, 'Ốp lưng MagSafe iPhone 15','Ốp lưng silicone MagSafe cho iPhone 15 Pro Max',                      1290000,  80, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/o/p/op-lung-silicone-magsafe-iphone-15-pro-max.png', NOW(), 3),
(13, 'iPad Air M2',             'iPad Air M2 11 inch 2024, 128GB WiFi',                                18990000, 18, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/i/p/ipad-air-m2-11-inch-2024.png', NOW(), 4),
(14, 'Samsung Galaxy Tab S9 FE', 'Samsung Galaxy Tab S9 FE 6GB/128GB WiFi, S-Pen',                      9490000, 22, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/s/a/samsung-galaxy-tab-s9-fe.png', NOW(), 4),
(15, 'Xiaomi Pad 6',            'Xiaomi Pad 6 8GB/128GB, màn hình 11 inch 144Hz',                      7490000, 35, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/x/i/xiaomi-pad-6_2_.png', NOW(), 4),
(16, 'Apple Watch Series 9',    'Apple Watch Series 9 GPS 45mm, chip S9, Double Tap',                  11990000, 15, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/a/p/apple-watch-series-9.png', NOW(), 5),
(17, 'Samsung Galaxy Watch 6',  'Samsung Galaxy Watch 6 Classic 47mm Bluetooth',                        8990000, 20, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/s/a/samsung-galaxy-watch-6-classic.png', NOW(), 5),
(18, 'Xiaomi Watch S3',         'Xiaomi Watch S3, AMOLED 1.43 inch, GPS, SpO2',                         3990000, 30, 'https://cdn2.cellphones.com.vn/insecure/rs:fill:0:358/q:90/plain/https://cellphones.com.vn/media/catalog/product/x/i/xiaomi-watch-s3.png', NOW(), 5);

-- Orders (CONFIRMED)
INSERT INTO orders (id, user_id, order_date, total_amount, status, shipping_name, shipping_phone, shipping_address) VALUES
(1, 2, '2026-05-01 10:30:00', 39480000, 'CONFIRMED', 'Trần Thị Lan', '0912345678', '45 Lê Lợi, Q.1, TP.HCM'),
(2, 3, '2026-05-03 14:15:00', 47480000, 'CONFIRMED', 'Phạm Minh Tuấn', '0923456789', '78 Hai Bà Trưng, Q.3, TP.HCM'),
(3, 4, '2026-05-05 09:00:00', 53980000, 'CONFIRMED', 'Lê Hoàng Mai', '0934567890', '200 CMT8, Q.10, TP.HCM'),
(4, 5, '2026-05-07 16:45:00', 25470000, 'CONFIRMED', 'Võ Thanh Hùng', '0945678901', '56 ĐBP, Q.Bình Thạnh, TP.HCM'),
(5, 2, '2026-05-10 11:20:00', 11990000, 'CONFIRMED', 'Trần Thị Lan', '0912345678', '45 Lê Lợi, Q.1, TP.HCM'),
(6, 3, '2026-05-12 08:30:00', 16990000, 'PENDING',   'Phạm Minh Tuấn', '0923456789', '78 Hai Bà Trưng, Q.3, TP.HCM');

-- OrderDetails
INSERT INTO order_details (id, order_id, product_id, quantity, unit_price) VALUES
-- Đơn 1: iPhone 15 Pro Max + AirPods Pro 2
(1,  1, 1,  1, 32990000),
(2,  1, 9,  1, 6490000),
-- Đơn 2: Samsung S24 Ultra + Galaxy Buds FE + Xiaomi 14
(3,  2, 2,  1, 30990000),
(4,  2, 10, 1, 2490000),
(5,  2, 3,  1, 16990000),
-- Đơn 3: MacBook Air M3 + iPad Air M2 + Sạc 20W
(6,  3, 5,  1, 32990000),
(7,  3, 13, 1, 18990000),
(8,  3, 11, 2, 590000),
-- Đơn 4: Xiaomi Pad 6 + Apple Watch S9 + Ốp lưng + Sạc
(9,  4, 15, 1, 7490000),
(10, 4, 16, 1, 11990000),
(11, 4, 12, 2, 1290000),
(12, 4, 11, 1, 590000),
-- Đơn 5: Apple Watch Series 9
(13, 5, 16, 1, 11990000),
-- Đơn 6 (PENDING): Xiaomi 14
(14, 6, 3,  1, 16990000);
