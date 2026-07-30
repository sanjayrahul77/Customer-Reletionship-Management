# Customer Relationship Management System

## Abstract
This CRM web application centralizes customer records, product inventory, sales, complaints, employees, and summary reports for a small organization.

## Introduction, Problem Statement, and Objectives
Manual spreadsheets make customer data difficult to search, update, and report on. This system provides role-based access, validated data entry, searchable records, stock-aware sales creation, and live operational summaries.

## Existing vs proposed system
The existing approach uses disconnected files and manual calculations. The proposed Java/JSP system uses MySQL relationships, secure sessions, reusable DAO methods, and responsive pages.

## Requirements
- Software: JDK 17, MySQL 8, Apache Tomcat 10, Maven, browser.
- Hardware: dual-core CPU, 4 GB RAM, 1 GB free storage.

## Database schema
`employees`, `customers`, `products`, `sales`, and `complaints`. The `sales` table references both a customer and a product. The `complaints` table references a customer.

```mermaid
erDiagram
  CUSTOMERS ||--o{ SALES : places
  PRODUCTS ||--o{ SALES : contains
  CUSTOMERS ||--o{ COMPLAINTS : submits
  EMPLOYEES { int employee_id PK
              string role }
  CUSTOMERS { int customer_id PK }
  PRODUCTS { int product_id PK
             decimal price }
```

## Use cases

```mermaid
flowchart LR
  Admin --> Login
  Employee --> Login
  Admin --> "Manage employees"
  Admin --> "Manage customers/products/sales/complaints"
  Employee --> "Manage customers/products/sales/complaints"
  Employee --> Reports
```

## Main flow

```mermaid
sequenceDiagram
  participant U as User
  participant S as Servlet
  participant D as DAO
  participant M as MySQL
  U->>S: Submit form
  S->>S: Validate session and input
  S->>D: Call prepared query
  D->>M: Execute JDBC statement
  M-->>D: Result
  D-->>S: Model/result
  S-->>U: Redirect or JSP page
```

## Modules
Authentication manages login, logout, and sessions. Customer and product modules provide CRUD and search. Sales reduces product stock in one database transaction. Complaints track support status. Only administrators can open employee management. Dashboard and reports aggregate live data.

## Testing checklist
- Login as admin and employee; confirm employee receives HTTP 403 for `/employees`.
- Add, search, edit, and delete a customer/product with no related record.
- Create a sale; confirm its product stock reduces.
- Attempt an over-stock sale; confirm it is rejected.
- Add and remove a complaint; confirm dashboard pending count changes.
- Verify duplicate customer email and phone are rejected by MySQL.

## Screenshot placeholders
- `screenshots/login.png` — login page
- `screenshots/dashboard.png` — dashboard cards and recent customers
- `screenshots/customers.png` — customer management page
- `screenshots/sales.png` — sale form and sales history

## Future enhancements
Add pagination, CSV/PDF export, email notifications, audit logs, assignment of complaints to employees, charts, and password-reset workflows.

## Conclusion
The project demonstrates MVC architecture, JDBC prepared statements, session authentication, relational database constraints, and a responsive Bootstrap user interface.
