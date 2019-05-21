# Classic Store (JavaFX + MySQL)

Database course project for COMP333 at Birzeit University (2019). It's a desktop store-management app built with JavaFX (FXML) on a MySQL database.

Built as a team project.

## Features

- **Employee login:** checks credentials against the `employee` table.
- **Products:** add, update and list the store's stock and the full product catalogue (barcode, brand, size, type, price, quantity).
- **Customers and suppliers:** add and update them, and record which supplier sells which product at what price.
- **Buying from suppliers:** creates an order, its line items and an invoice in one flow, and updates stock.
- **Selling to customers:** sales orders, details and invoices.
- **Report screen:** totals for employees, customers, suppliers and products, money spent buying versus earned selling, number of orders and items sold.
- **Soft delete:** rows are hidden with an `Exist` flag instead of being removed.

## Database

[`schema.sql`](schema.sql) creates the `classicstore` database. It has 13 tables: `employee`, `customer`, `supplier`, `product`, `allProducts`, `store`, `orders` / `invoices` / `detailss` (sales), `orderb` / `invoiceb` / `detailsb` (purchases) and `supplierhasproduct`. It also inserts one admin employee to log in with.

## Running

1. Run `schema.sql` in MySQL 8.
2. Set the database credentials:
   ```bash
   export CLASSICSTORE_DB_USER=root
   export CLASSICSTORE_DB_PASSWORD=...
   ```
3. Download `mysql-connector-java-8.0.15.jar` into a `lib/` folder at the project root (the NetBeans and Eclipse project files expect it there). Open the project in NetBeans with JavaFX (Java 8) and run `classicstore.ClassicStore`. Log in with employee ID `1` and password `1` (the admin row inserted by `schema.sql`).

## Known limitations

- SQL queries are built by string concatenation, not `PreparedStatement`, so the app is open to SQL injection.
- Employee passwords are stored in plain text.
- The login and home-screen background images are plain placeholders; the originals were web photos that aren't ours to publish.
