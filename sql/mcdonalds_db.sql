-- ============================================================
-- File name : mcdonalds_db.sql
-- Purpose   : Creates and fills the database used in Topic 13
--             (13.2 Accessing Relational Databases).
-- Component : McDonald's Order and Sales System - menu table
-- Run as    : the MySQL root user (or any user that may create
--             databases and users), e.g. in MySQL Workbench
-- ============================================================

-- Remove the old copy so the script can be run again safely
DROP DATABASE IF EXISTS mcdonalds_db;

-- Create the database and make it the current database
CREATE DATABASE mcdonalds_db;
USE mcdonalds_db;

-- Table product: one row for each item on the menu.
-- The columns match the attributes of the Java class Product.
CREATE TABLE product (
    product_no INT          NOT NULL,   -- unique product number, e.g. 101
    name       VARCHAR(50)  NOT NULL,   -- product name shown on the menu
    price      DECIMAL(6,2) NOT NULL,   -- unit price in RM, e.g. 16.90
    PRIMARY KEY (product_no)            -- no two products share a number
);

-- Starting menu data (the same products as data/menu.csv)
INSERT INTO product (product_no, name, price) VALUES
    (101, 'Big Mac',       16.90),
    (102, 'McChicken',     16.90),
    (103, 'French Fries',   4.90),
    (104, 'Coca-Cola',      4.50),
    (105, 'McFlurry Oreo',  6.50);

-- A separate user for the Java program, so the program never uses root.
-- The user may only work with the tables of mcdonalds_db.
CREATE USER IF NOT EXISTS 'bitp3113'@'localhost' IDENTIFIED BY 'oop2026';
GRANT SELECT, INSERT, UPDATE, DELETE ON mcdonalds_db.* TO 'bitp3113'@'localhost';

-- Check the result
SELECT * FROM product;
