-- sql/schema.sql
CREATE DATABASE IF NOT EXISTS telephone_accessories_db;

USE telephone_accessories_db;

-- Table brands
CREATE TABLE IF NOT EXISTS brands (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    country VARCHAR(100),
    logo_url VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table categories
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table accessories
CREATE TABLE IF NOT EXISTS accessories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    type VARCHAR(100) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    description TEXT,
    image_url VARCHAR(255),
    category_id BIGINT,
    brand_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL,
    FOREIGN KEY (brand_id) REFERENCES brands(id) ON DELETE SET NULL
);

-- Indexes
CREATE INDEX idx_accessories_name ON accessories(name);
CREATE INDEX idx_accessories_category ON accessories(category_id);
CREATE INDEX idx_accessories_brand ON accessories(brand_id);
CREATE INDEX idx_accessories_type ON accessories(type);

-- Insert sample data
INSERT INTO brands (name, country) VALUES 
    ('Apple', 'USA'),
    ('Samsung', 'South Korea'),
    ('Google', 'USA'),
    ('Xiaomi', 'China');

INSERT INTO categories (name) VALUES 
    ('Coques'),
    ('Chargeurs'),
    ('Écouteurs'),
    ('Protecteurs écran'),
    ('Câbles');

-- Trigger for updated_at
DELIMITER $$
CREATE TRIGGER update_accessories_updated_at 
    BEFORE UPDATE ON accessories 
    FOR EACH ROW 
BEGIN
    SET NEW.updated_at = CURRENT_TIMESTAMP;
END$$
DELIMITER ;