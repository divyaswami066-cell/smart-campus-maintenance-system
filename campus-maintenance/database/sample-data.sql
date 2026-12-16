-- Safe to re-run. Uses natural keys and inserts only when absent; never deletes or updates rows.
USE campus_maintenance_db;

INSERT INTO departments (department_name, building, floor)
SELECT 'CampusCare Demo Department', 'Block Demo', 1
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name='CampusCare Demo Department');
SET @demo_department_id := (SELECT department_id FROM departments WHERE department_name='CampusCare Demo Department' LIMIT 1);

-- Demo password is intentionally illustrative. Change it and add password hashing before any real deployment.
INSERT INTO users (name, full_name, email, password, phone, role, department_id)
SELECT 'CampusCare Technician', 'CampusCare Technician', 'campuscare.tech@example.invalid', 'ChangeMe123', '0000000000', 'TECHNICIAN', @demo_department_id
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email='campuscare.tech@example.invalid');

INSERT INTO assets (asset_name, asset_code, asset_type, department_id, location, purchase_date, status, asset_status)
SELECT 'Demo Desktop', 'CAMPUSCARE-DEMO-001', 'COMPUTER', @demo_department_id, 'Demo Lab', '2025-06-15', 'ACTIVE', 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM assets WHERE asset_code='CAMPUSCARE-DEMO-001');

-- Example request creation is intentionally omitted to avoid duplicate requests on repeated imports.
-- Create one through POST /api/requests using an existing reporter ID and the demo asset ID.

