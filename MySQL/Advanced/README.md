# MySQL — Advanced

Explore database administration, access control, performance, reliability, and secure application development. Complete the earlier levels first.

## Learning goals

By the end of this level, you should be able to manage database permissions, inspect query plans, perform basic backup and restore tasks, and apply secure database development practices.

## 1. Users and least-privilege access

Create separate accounts for administration and application use. Grant only the permissions each account needs.

```sql
CREATE USER 'app_reader'@'localhost'
IDENTIFIED BY 'Use-A-Unique-Secret-Here';

GRANT SELECT
ON shop_lab.*
TO 'app_reader'@'localhost';

SHOW GRANTS FOR 'app_reader'@'localhost';
```

Use a unique secret in your own local lab; never commit credentials to Git. Learn how to revoke access with `REVOKE` and remove lab accounts when finished. Avoid granting global privileges unless there is a clear administrative need.

## 2. Query performance and EXPLAIN

Use `EXPLAIN` to inspect how MySQL plans to execute a query.

```sql
EXPLAIN
SELECT order_id, order_date
FROM orders
WHERE customer_id = 1;
```

Study table access types, possible keys, selected keys, estimated rows, and join order. Compare query plans before and after adding an appropriate index. Avoid adding indexes blindly.

## 3. Transactions and isolation

Review ACID properties and MySQL transaction isolation levels. Learn how concurrent transactions can cause dirty reads, non-repeatable reads, and phantom reads. Use separate local sessions to observe behavior with small sample tables.

## 4. Backup and restore

Learn logical backups with MySQL's `mysqldump` utility. Practice with a disposable database and verify that the backup can be restored.

```bash
mysqldump -u root -p shop_lab > shop_lab_backup.sql
mysql -u root -p shop_lab < shop_lab_backup.sql
```

The restore command targets the named database. Confirm the target is your disposable lab database before restoring; restoration can replace existing data. Store backups securely and do not put real credentials or sensitive records in the repository.

## 5. Secure application queries

- Use parameterized queries or prepared statements rather than building SQL by concatenating untrusted input.
- Validate input according to the application's requirements.
- Use a dedicated database account with limited permissions.
- Keep credentials outside source control, such as in environment variables or a managed secrets store.
- Use encrypted connections where appropriate.
- Keep MySQL and client libraries patched.
- Avoid exposing database services publicly; restrict network access to trusted application hosts.

### Parameterized query concept

The exact placeholder syntax depends on the language and database driver. Use the driver's parameter-binding API rather than inserting user input into the SQL string.

```sql
SELECT customer_id, full_name
FROM customers
WHERE email = ?;
```

The application binds the email value separately through its database driver.

## 6. Stored routines and triggers

Learn when stored procedures and triggers are useful, how to define them, and how they affect maintainability and debugging. Keep business rules understandable and test their behavior in a local database.

## Exercises

1. Create a read-only account for a reporting task and verify that it cannot modify records.
2. Create a separate account for a sample application with only the required table privileges.
3. Use EXPLAIN to compare a query before and after adding a suitable index.
4. Perform a backup of a disposable database and restore it to a separate test database.
5. Demonstrate a transaction rollback after a validation check fails.
6. Review a sample application query and replace unsafe string concatenation with parameter binding in the application's language.
7. Document a basic database access and backup policy for your lab.

## Mini project: Secure database deployment plan

Design a small application database and document:

- Database schema and relationships.
- Application and administrator accounts.
- Least-privilege grants.
- Index choices and EXPLAIN results.
- Backup and restore procedure.
- Credential storage and network restrictions.
- A test plan for parameterized queries and transaction handling.

Do not test against databases or systems you do not own or have explicit permission to assess.

## Completion checklist

- [ ] I can create users and grant least-privilege access.
- [ ] I can inspect query plans with EXPLAIN.
- [ ] I understand transaction isolation concepts.
- [ ] I can back up and restore a disposable database.
- [ ] I understand parameterized queries and credential handling.
- [ ] I can document a secure database deployment.

**Next:** Apply these skills in the [Projects](../Projects/README.md) section.
