-- PostgreSQL setup for OrderApp
-- Usage: run this as a superuser (postgres)

-- Create application user and database
CREATE USER order_user WITH PASSWORD 'order_pass';
CREATE DATABASE orderdb OWNER order_user;

\connect orderdb

-- Create orders table
CREATE TABLE IF NOT EXISTS orders (
  id SERIAL PRIMARY KEY,
  product_name VARCHAR(255) NOT NULL,
  quantity INTEGER NOT NULL,
  price NUMERIC(10,2) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
