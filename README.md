# ATV Rental – Java Swing + MySQL

A desktop application for an ATV (quad bike) rental center. Clients log in, browse the available ATVs, and manage their own reservations. The data lives in a MySQL database that also contains functions, procedures and triggers (see [`database/`](database/)).

## Features

- Login against the `useri` table
- List all ATVs with brand, model, year, stock and price per day
- List the logged-in client's reservations
- Add a reservation (ATV id plus start and end date, `YYYY-MM-DD`)
- Delete one of your own reservations

The total price of a reservation and the stock updates are handled inside the database by triggers, not in the Java code.

## Tech

- Java 23 (as set in `pom.xml`), Swing for the interface
- JDBC with MySQL Connector/J 8.1.0, queries use `PreparedStatement`
- MySQL (tested with MariaDB 10.11) for the data
- Maven project

## Project structure

```
src/main/java/org/example/
    Main.java                 starts the app and opens the login window
    LoginFrame.java           login window and authentication query
    Afis.java                 main menu: ATVs, my reservations, add, delete
    DatabaseConnection.java   JDBC connection settings
database/                     SQL scripts, ER diagram, data exports (has its own README)
pom.xml
```

## How to run

1. Set up the database by following the steps in [`database/README.md`](database/README.md).
2. Open `src/main/java/org/example/DatabaseConnection.java` and set your MySQL user and password.
3. Open the project in an IDE such as IntelliJ IDEA (it reads `pom.xml` and downloads the dependencies) and run `Main`.

Demo login: user `Popescu`, password `Ion` (all data in the database is fictional).

## Known limitations

- The database user and password are written directly in `DatabaseConnection.java`.
- Passwords are stored and compared in plain text.
- The application does not check the stock or the dates before inserting a reservation, and neither does the database (see the limitations in `database/README.md`).
- `pom.xml` lists JavaFX dependencies that the Swing interface does not use.
