# MySQL

Learn relational database fundamentals and practice SQL with a local MySQL database.

## Learning path

- [Beginner](Beginner/README.md) — database basics, setup, tables, CRUD, filtering, and sorting.
- [Intermediate](Intermediate/README.md) — relationships, joins, aggregate queries, normalization, indexes, and transactions.
- [Advanced](Advanced/README.md) — users and permissions, query performance, backups, transactions, and secure application practices.

### Beginner — Database fundamentals
- Understand databases, tables, rows, columns, and data types.
- Install MySQL Community Server and connect with MySQL Workbench or the MySQL command-line client.
- Create and select a database with `CREATE DATABASE` and `USE`.
- Create tables with appropriate data types and constraints.
- Add, retrieve, change, and remove records with `INSERT`, `SELECT`, `UPDATE`, and `DELETE`.
- Filter and sort results with `WHERE`, `ORDER BY`, and `LIMIT`.

**Practice:** Build a small library database with books and authors.

### Intermediate — Relational database skills
- Use primary keys and foreign keys.
- Model one-to-one, one-to-many, and many-to-many relationships.
- Combine data with `INNER JOIN`, `LEFT JOIN`, and other joins.
- Summarize data with `COUNT`, `SUM`, `AVG`, `GROUP BY`, and `HAVING`.
- Use subqueries, views, and indexes.
- Understand normalization and transactions.

**Practice:** Build an inventory database with products, categories, and orders.

### Advanced — Administration and security
- Create database users and assign least-privilege permissions.
- Apply `GRANT` and `REVOKE` in a local practice environment.
- Review indexes and use `EXPLAIN` to understand query performance.
- Use transactions and understand ACID properties.
- Practice backup and restore with sample databases.
- Learn about parameterized queries, input validation, and SQL injection prevention.

**Practice:** Secure a sample application database by separating application and administrator accounts and granting only the permissions each needs.

### Projects
1. **Student Records Database** — students, courses, enrollments, and grades.
2. **Personal Inventory Tracker** — products, categories, quantities, and suppliers.
3. **Small Store Database** — customers, orders, order items, and product inventory.
4. **Library Management Database** — books, authors, members, and loans.

## Getting started

1. Install MySQL Community Server from the [official MySQL downloads page](https://dev.mysql.com/downloads/mysql/).
2. Optionally install [MySQL Workbench](https://dev.mysql.com/downloads/workbench/) for a graphical interface.
3. Start with a local database and use fictional practice data.
4. Save your SQL scripts in a project folder so you can review and improve them.

## Suggested folder structure

```text
MySQL/
├── README.md
├── Beginner/
│   └── README.md
├── Intermediate/
│   └── README.md
├── Advanced/
│   └── README.md
└── Projects/
```

Keep all exercises on databases you own or are explicitly authorized to use. Never test queries or security techniques against systems without permission.
