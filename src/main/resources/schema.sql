-- ===================================================================
-- NexusSwarm Warehouse Management Database Schema (MySQL 8.x / 5.7+)
-- ===================================================================

CREATE DATABASE IF NOT EXISTS nexusswarm_db;
USE nexusswarm_db;

-- Drop tables in reverse order of foreign keys
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS skus;
DROP TABLE IF EXISTS tasks;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS activity_logs;
DROP TABLE IF EXISTS warehouse_racks;

-- 1. Users Table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    role VARCHAR(20) NOT NULL DEFAULT 'STAFF',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    initials VARCHAR(10),
    color VARCHAR(30) DEFAULT 'var(--violet)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. SKUs / Inventory Table
CREATE TABLE skus (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sku_code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(100) NOT NULL,
    zone VARCHAR(10) NOT NULL,
    rack VARCHAR(20) NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    reorder_threshold INT NOT NULL DEFAULT 100,
    status VARCHAR(20) NOT NULL DEFAULT 'OK',
    unit_price DECIMAL(10,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. Orders Table
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    customer_name VARCHAR(150) NOT NULL,
    total_items INT NOT NULL DEFAULT 1,
    total_value VARCHAR(50) NOT NULL,
    stage INT NOT NULL DEFAULT 0, -- 0: Placed, 1: Picking, 2: Packed, 3: Ready, 4: Dispatched
    eta VARCHAR(100) DEFAULT 'Today',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. Order Items Table
CREATE TABLE order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    sku_code VARCHAR(50) NOT NULL,
    item_name VARCHAR(150),
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10,2) DEFAULT 0.00,
    CONSTRAINT fk_order_items_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. Floor Tasks Table
CREATE TABLE tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    zone VARCHAR(10) NOT NULL,
    priority VARCHAR(20) NOT NULL DEFAULT 'MED', -- HIGH, MED, LOW
    status VARCHAR(20) NOT NULL DEFAULT 'TODO',   -- TODO, DOING, DONE
    assigned_to VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. Activity Log Feed
CREATE TABLE activity_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    action_text TEXT NOT NULL,
    color VARCHAR(30) DEFAULT 'var(--cyan)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 7. Warehouse Floor Racks Table
CREATE TABLE warehouse_racks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE, -- e.g. A1, A2 ... E8
    zone VARCHAR(10) NOT NULL,
    rack_number INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'OK', -- OK, LOW, CRIT, EMPTY
    units_stored INT NOT NULL DEFAULT 0,
    capacity INT NOT NULL DEFAULT 1000,
    last_counted VARCHAR(50) DEFAULT 'Today'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
