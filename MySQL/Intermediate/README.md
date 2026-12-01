# MySQL — Intermediate

Build on basic SQL by designing related tables, joining data, summarizing results, and working with transactions.

## Learning goals

By the end of this level, you should be able to model relationships, use joins and aggregate functions, and explain normalization, indexes, and transactions.

## 1. Primary and foreign keys

A primary key uniquely identifies a row. A foreign key links a row to a key in another table.

```sql
CREATE DATABASE shop_lab;
USE shop_lab;

CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date DATE NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);
```

This is a one-to-many relationship: one customer can have multiple orders.

## 2. Insert related records

```sql
INSERT INTO customers (full_name, email)
VALUES
    ('Taylor Reed', 'taylor@example.test'),
    ('Jordan Park', 'jordan@example.test');

INSERT INTO orders (customer_id, order_date)
VALUES
    (1, '2026-01-10'),
    (1, '2026-01-15'),
    (2, '2026-01-18');
```

Use reserved example domains such as `example.test` for fictional data.

## 3. Join tables

```sql
SELECT
    customers.full_name,
    orders.order_id,
    orders.order_date
FROM customers
INNER JOIN orders
    ON customers.customer_id = orders.customer_id;
```

- `INNER JOIN`: returns matching rows from both tables.
- `LEFT JOIN`: returns every row from the left table and matching rows from the right.
- `RIGHT JOIN`: returns every row from the right table and matching rows from the left.

## 4. Aggregate and group results

```sql
SELECT customer_id, COUNT(*) AS order_count
FROM orders
GROUP BY customer_id
HAVING COUNT(*) >= 2;
```

Practice `COUNT`, `SUM`, `AVG`, `MIN`, and `MAX`. Remember: `WHERE` filters rows before grouping; `HAVING` filters grouped results.

## 5. Subqueries and views

```sql
SELECT full_name
FROM customers
WHERE customer_id IN (
    SELECT customer_id
    FROM orders
);

CREATE VIEW customer_order_counts AS
SELECT customer_id, COUNT(*) AS order_count
FROM orders
GROUP BY customer_id;
```

A view stores a query definition, not necessarily a separate copy of its result.

## 6. Normalization and indexes

- Learn why repeating the same facts in multiple places can cause update anomalies.
- Understand first, second, and third normal forms (1NF, 2NF, 3NF).
- Add indexes to columns frequently used for searches or joins.
- Understand that indexes can speed up reads but add storage and write overhead.

```sql
CREATE INDEX idx_orders_customer_id
ON orders(customer_id);
```

## 7. Transactions

```sql
START TRANSACTION;

UPDATE accounts
SET balance = balance - 25.00
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 25.00
WHERE account_id = 2;

-- Use COMMIT only after validating the intended changes.
COMMIT;
-- Use ROLLBACK instead of COMMIT if the operation should be cancelled.
```

Run transaction exercises only in your disposable practice database. Understand ACID: atomicity, consistency, isolation, and durability.

## Exercises

1. Create `customers`, `orders`, and `order_items` tables with primary and foreign keys.
2. Insert fictional customers and orders.
3. Write an INNER JOIN to show each order with its customer.
4. Write a LEFT JOIN to show customers even if they have no orders.
5. Count orders per customer and filter groups with HAVING.
6. Create a view showing order totals.
7. Add an index to a foreign-key or frequently queried column.
8. Use a transaction to make a set of sample changes, then test both COMMIT and ROLLBACK.

## Mini project: Inventory and orders

Build a database with products, categories, customers, orders, and order items. Include appropriate keys and constraints. Write queries for low-stock products, order totals, most-ordered products, and customer order history.

## Completion checklist

- [ ] I can create primary and foreign keys.
- [ ] I can explain one-to-many and many-to-many relationships.
- [ ] I can write INNER and LEFT JOIN queries.
- [ ] I can use aggregate functions, GROUP BY, and HAVING.
- [ ] I understand subqueries, views, normalization, and indexes.
- [ ] I can use transactions in a practice database.

**Next:** Continue to [Advanced](../Advanced/README.md).
