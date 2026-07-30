CREATE DATABASE IF NOT EXISTS crm_system;
USE crm_system;

-- Employees Table
CREATE TABLE employees (
  employee_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role ENUM('ADMIN', 'EMPLOYEE') NOT NULL DEFAULT 'EMPLOYEE',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Customers Table
CREATE TABLE customers (
  customer_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  phone VARCHAR(20) NOT NULL UNIQUE,
  address VARCHAR(255),
  city VARCHAR(80) NOT NULL,
  state VARCHAR(80) NOT NULL,
  date_added TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Products Table
CREATE TABLE products (
  product_id INT AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(150) NOT NULL,
  category VARCHAR(100) NOT NULL,
  price DECIMAL(12, 2) NOT NULL CHECK (price >= 0),
  stock_quantity INT NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sales Table
CREATE TABLE sales (
  sale_id INT AUTO_INCREMENT PRIMARY KEY,
  customer_id INT NOT NULL,
  product_id INT NOT NULL,
  quantity INT NOT NULL CHECK (quantity > 0),
  total_price DECIMAL(12, 2) NOT NULL,
  sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE RESTRICT,
  FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE RESTRICT
);

-- Complaints Table
CREATE TABLE complaints (
  complaint_id INT AUTO_INCREMENT PRIMARY KEY,
  customer_id INT NOT NULL,
  complaint_description TEXT NOT NULL,
  status ENUM('Pending', 'In Progress', 'Resolved') NOT NULL DEFAULT 'Pending',
  created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE RESTRICT
);

-- Indexes
CREATE INDEX idx_customers_name ON customers(name);
CREATE INDEX idx_products_name ON products(product_name);

-- Initial Seed Data
INSERT INTO employees (name, email, password, role) VALUES
  ('System Administrator', 'admin@crm.com', 'Admin@123', 'ADMIN'),
  ('Rahul Sharma', 'rahul@crm.com', 'Employee@123', 'EMPLOYEE');

INSERT INTO customers (name, email, phone, address, city, state) VALUES
  ('Aarav Mehta', 'aarav.mehta@example.com', '9876543210', '12 MG Road', 'Mumbai', 'Maharashtra'),
  ('Priya Nair', 'priya.nair@example.com', '9876543211', '45 Park Street', 'Kolkata', 'West Bengal');

INSERT INTO products (product_name, category, price, stock_quantity) VALUES
  ('CRM Basic License', 'Software', 4999.00, 50),
  ('CRM Professional License', 'Software', 9999.00, 30),
  ('Customer Support Package', 'Service', 2499.00, 100);
