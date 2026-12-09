# Library Database (MySQL)

A small relational database for a library: `members`, `books` and `loans`,
linked with primary and foreign keys, with sample data.

Queries cover joins, a subquery, `GROUP BY` and `HAVING`.

This is a standalone SQL project; the Java app in this repository does not use it.

## Run
    mysql -u root -p < schema.sql
    mysql -u root -p < queries.sql

Note: `schema.sql` drops and recreates the three tables.
