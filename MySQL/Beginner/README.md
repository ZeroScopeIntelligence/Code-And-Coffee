# MySQL — Beginner

Start here if you are new to relational databases or SQL. Use a local MySQL installation and fictional practice data.

## Learning goals

By the end of this level, you should be able to explain how relational databases work, create a database and tables, and perform basic CRUD operations.

## 1. Database basics

Learn these terms:

- **Database:** an organized collection of data.
- **Table:** data arranged into rows and columns.
- **Row:** one record in a table.
- **Column:** one attribute of a record.
- **Primary key:** a column (or set of columns) that uniquely identifies each row.
- **SQL:** the language used to define, query, and manage relational data.

## 2. Set up MySQL

1. Install [MySQL Community Server](https://dev.mysql.com/downloads/mysql/).
2. Optionally install [MySQL Workbench](https://dev.mysql.com/downloads/workbench/).
3. Connect to your local server.
4. Create a dedicated practice database; do not experiment on production data.

## 3. Create a database and table

```sql
CREATE DATABASE code_coffee;
USE code_coffee;

CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    published_year YEAR
);
```

## 4. Add and read records

```sql
INSERT INTO books (title, author, published_year)
VALUES
    ('The SQL Starter', 'Alex Morgan', 2022),
    ('Learning Databases', 'Jamie Lee', 2024);

SELECT * FROM books;
SELECT title, author FROM books;
```

## 5. Filter and sort

```sql
SELECT * FROM books
WHERE published_year >= 2023
ORDER BY title ASC;

SELECT * FROM books
LIMIT 5;
```

Practice operators such as `=`, `<>`, `>`, `<`, `LIKE`, `IN`, and `BETWEEN`.

## 6. Update and delete safely

```sql
UPDATE books
SET published_year = 2023
WHERE book_id = 1;

DELETE FROM books
WHERE book_id = 2;
```

**Important:** Before running an `UPDATE` or `DELETE`, run a `SELECT` with the same `WHERE` condition to confirm which rows will be affected. Avoid running these statements without a `WHERE` clause when you intend to change only selected records.

## Exercises

1. Create a database named `school`.
2. Create a `students` table with an auto-increment ID, first name, last name, and email.
3. Insert at least five fictional students.
4. Select all students and then select only their names.
5. Find students whose last name begins with a chosen letter using `LIKE`.
6. Sort students alphabetically and limit the result to three rows.
7. Update one student's email and verify the change.
8. Delete one test record using its ID.

## Mini project: Library starter database

Create a `library` database and a `books` table. Add at least five fictional books. Write queries to list all books, search by author, sort by title, and find books published after a chosen year.

## Completion checklist

- [ ] I can explain databases, tables, rows, and columns.
- [ ] I can create and select a database.
- [ ] I can create a table with suitable data types.
- [ ] I can use INSERT and SELECT.
- [ ] I can filter and sort query results.
- [ ] I can safely update and delete selected records.

**Next:** Continue to [Intermediate](../Intermediate/README.md).
