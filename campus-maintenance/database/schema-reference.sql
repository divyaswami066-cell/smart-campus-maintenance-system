-- Reference schema matching this project's entity mappings and inspected legacy columns.
-- Safe for an empty database. Existing installations are managed with Hibernate update;
-- do not run destructive migrations against a populated campus database.
CREATE DATABASE IF NOT EXISTS campus_maintenance_db;
USE campus_maintenance_db;

CREATE TABLE IF NOT EXISTS departments (
  department_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  department_name VARCHAR(100) NOT NULL UNIQUE,
  building VARCHAR(100) NOT NULL,
  floor INT,
  building_name VARCHAR(100), floor_number INT, created_at TIMESTAMP NULL
);
CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL, full_name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE, password VARCHAR(255) NOT NULL,
  phone VARCHAR(15), role VARCHAR(30) NOT NULL, department_id BIGINT,
  is_active BOOLEAN, created_at TIMESTAMP NULL,
  CONSTRAINT fk_users_department FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
CREATE TABLE IF NOT EXISTS assets (
  asset_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  asset_name VARCHAR(100) NOT NULL, asset_code VARCHAR(50) NOT NULL UNIQUE,
  asset_type VARCHAR(50) NOT NULL, description TEXT, location VARCHAR(100),
  purchase_date DATE, status ENUM('ACTIVE','INACTIVE','UNDER_MAINTENANCE'),
  asset_status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE', department_id BIGINT NOT NULL,
  created_at TIMESTAMP NULL,
  CONSTRAINT fk_assets_department FOREIGN KEY (department_id) REFERENCES departments(department_id)
);
CREATE TABLE IF NOT EXISTS service_requests (
  request_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL, description TEXT NOT NULL,
  priority VARCHAR(20) NOT NULL, status VARCHAR(30) NOT NULL,
  request_date TIMESTAMP NULL, assigned_date DATETIME NULL, resolution_date DATETIME NULL,
  resolved_at DATETIME(6) NULL, closed_date DATETIME NULL,
  user_id BIGINT NOT NULL, asset_id BIGINT NOT NULL, technician_id BIGINT,
  CONSTRAINT fk_requests_user FOREIGN KEY (user_id) REFERENCES users(user_id),
  CONSTRAINT fk_requests_asset FOREIGN KEY (asset_id) REFERENCES assets(asset_id),
  CONSTRAINT fk_requests_technician FOREIGN KEY (technician_id) REFERENCES users(user_id)
);
CREATE TABLE IF NOT EXISTS maintenance_updates (
  update_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  request_id BIGINT NOT NULL, updated_by BIGINT NOT NULL, technician_id BIGINT NOT NULL,
  update_description TEXT NOT NULL, updated_status VARCHAR(30) NOT NULL,
  old_status VARCHAR(30), new_status VARCHAR(30), update_date TIMESTAMP NULL,
  CONSTRAINT fk_updates_request FOREIGN KEY (request_id) REFERENCES service_requests(request_id),
  CONSTRAINT fk_updates_updated_by FOREIGN KEY (updated_by) REFERENCES users(user_id),
  CONSTRAINT fk_updates_technician FOREIGN KEY (technician_id) REFERENCES users(user_id)
);
