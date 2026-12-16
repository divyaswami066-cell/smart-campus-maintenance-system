# CampusCare — Smart Campus Maintenance

Spring Boot 4.2 / Java 21 / Spring Data JPA / MySQL application. The existing Maven project is retained. The browser UI is served at `http://localhost:8080/`; REST endpoints are under `/api`.

## Run

1. Create the MySQL database if needed: `CREATE DATABASE campus_maintenance_db;`. Existing tables and rows are retained; Hibernate uses `update` and never uses `create` or `drop`.
2. Set the local environment variable `DB_PASSWORD` to the password for MySQL user `root` (default password is not stored in the repository). `DB_PASSWORD=...` is the only required local setting; JDBC URL and port are configured in `application.properties`.
3. From this directory run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).

`DB_PASSWORD` may be placed in an uncommitted local environment or IDE run configuration. No authentication provider has been configured: the role selector in the UI is a workspace view selector, not login/security. Deployments should add Spring Security and server-side authorization before production use.

## Data model and payloads

Tables are `departments`, `users`, `assets`, `service_requests`, and `maintenance_updates`, with generated BIGINT IDs and JPA foreign keys. A new service request uses this JSON:

```json
{"title":"Computer not starting","description":"Desktop does not boot","priority":"HIGH","userId":1,"assetId":1}
```

Add users with `role` of `ADMIN`, `STUDENT`, `FACULTY`, or `TECHNICIAN`. User passwords are write-only in API serialization (the current starter stores the supplied value; add password hashing before real use).

The inspected database already contained older naming variants and extra columns (including `full_name`, `request_date`, and `update_date`) and populated records. Entity mappings preserve these columns and the valid existing `updated_by` technician foreign key. Three historical `maintenance_updates.technician_id` values are orphaned, so that column is treated as a scalar for legacy rows; new updates set it to the selected technician ID. Setup does not delete or rewrite records.

## Endpoints

| Resource | Endpoints |
|---|---|
| Users | `POST/GET /api/users`, `GET/PUT/DELETE /api/users/{id}`, `GET /api/users/role/{role}`, `GET /api/users/department/{id}` |
| Departments | `POST/GET /api/departments`, `GET/PUT/DELETE /api/departments/{id}` |
| Assets | `POST/GET /api/assets`, `GET/PUT/DELETE /api/assets/{id}`, `GET /api/assets/department/{id}`, `/type/{type}`, `/status/{status}` |
| Requests | `POST/GET /api/requests`, `GET/PUT/DELETE /api/requests/{id}`, `GET /api/requests/user/{id}`, `/status/{status}`, `/priority/{priority}`, `PUT /api/requests/{id}/assign/{technicianId}`, `PUT /api/requests/{id}/status/{status}` |
| Maintenance updates | `POST/GET /api/maintenance-updates`, `GET/PUT/DELETE /api/maintenance-updates/{id}`, `GET /api/maintenance-updates/request/{requestId}` |

Request status changes follow OPEN → ASSIGNED → IN_PROGRESS → RESOLVED → CLOSED. The assignment endpoint requires `?admin=true`; status changes require either `?technicianId={id}` for the assigned technician or `?admin=true`. Reopening CLOSED as OPEN requires `admin=true`. These parameters validate caller context but are not authentication. Maintenance history is appendable and intentionally cannot be deleted through the API. Foreign key constraints prevent deleting referenced data.

## Frontend

The responsive CampusCare workspace is served at `/`. Its overview and module records load from the existing `/api` endpoints; it does not seed or display fake primary data. The overview shows live request, asset, department and user counts, request status/priority distributions, and recent requests. Service requests, assets, departments and people support create, edit, delete, search, sorting and client-side pagination. Requests can also advance through the existing status endpoint and show maintenance history. Forms use existing IDs and relationship payloads expected by the API. The role selector is a workspace context selector, not authentication; status updates retain the API's `admin=true` and assigned technician ID requirements.

## Postman

Import `postman/CampusCare.postman_collection.json`. Set `baseUrl` to `http://localhost:8080`. Request bodies use IDs for relationships; create a department, user, asset and then request in that order.

`database/schema-reference.sql` documents the five tables and foreign keys for a fresh install. `database/sample-data.sql` inserts only demo department, user and asset rows when their natural keys are absent; it can be rerun safely.

## Validation performed

The frontend JavaScript passed `node --check`, `mvnw.cmd -q -DskipTests package` completed, and `mvnw.cmd -q test` passed using the existing H2 test configuration. To verify live API behavior with campus data, run the app with a configured MySQL `DB_PASSWORD` as described above.
