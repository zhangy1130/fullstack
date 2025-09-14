CREATE TABLE products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '产品ID',
    name VARCHAR(255) NOT NULL COMMENT '产品名称',
    price DECIMAL(10, 2) NOT NULL COMMENT '产品价格',
    category_id BIGINT NOT NULL COMMENT '分类ID',
    image VARCHAR(255) COMMENT '产品图片路径',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_category_id (category_id),
    INDEX idx_name (name),
    INDEX idx_created_at (created_at)
) COMMENT '产品表';

CREATE TABLE categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
    name VARCHAR(100) NOT NULL COMMENT '分类名称',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    
    INDEX idx_name (name)
) COMMENT '分类表';

-- 插入分类数据
INSERT INTO categories (id, name) VALUES 
(1, '电子产品'),
(2, '服装配饰'),
(3, '家居家装'),
(4, '美妆个护'),
(5, '食品饮料');

-- 插入产品数据
INSERT INTO products (id, name, price, category_id, image) VALUES
(1, '无线蓝牙耳机', 299.00, 1, 'earphones.jpeg'),
(2, '智能手机', 3999.00, 1, 'smartphone.jpeg'),
(3, '男士休闲衬衫', 199.00, 2, 'MenShirt.jpeg'),
(4, '女士时尚手包', 599.00, 2, 'Handbag.jpg'),
(5, '现代简约台灯', 159.00, 3, 'DeskLamp.jpg'),
(6, '高档护肤品套装', 899.00, 4, 'SkinProductSet.jpg'),
(7, '进口咖啡豆', 99.00, 5, 'CoffeeBeans.jpeg'),
(8, '智能手表', 1299.00, 1, 'SmartWatch.jpg');

CREATE TABLE order_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '订单项ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    product_id BIGINT NOT NULL COMMENT '产品ID',
    quantity INT NOT NULL DEFAULT 1 COMMENT '数量',
    price DECIMAL(10, 2) NOT NULL COMMENT '单价',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_order_id (order_id),
    INDEX idx_product_id (product_id),
    INDEX idx_created_at (created_at)order_items
    
) COMMENT '订单项表';

-- 用户表
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    email VARCHAR(100) COMMENT '邮箱',
    role VARCHAR(50) NOT NULL DEFAULT 'ROLE_USER' COMMENT '角色',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_role (role),
    INDEX idx_created_at (created_at)
) COMMENT '用户表';

-- 插入默认用户
INSERT INTO users (username, password, email, role) VALUES 
('admin', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'admin@example.com', 'ROLE_ADMIN'),
('user', '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', 'user@example.com', 'ROLE_USER');