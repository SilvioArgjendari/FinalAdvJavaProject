# Book Review Application

A web application for browsing, reviewing, and managing books. Built with JavaServer Faces (JSF) 2.3, CDI, JPA/EclipseLink, PrimeFaces, and MySQL.

## Features

- **Browse books** — view top-rated and recently added books on the homepage
- **Search & filter** — search by title, author, genre, and average rating range
- **User reviews** — add and remove reviews with star ratings (1-5) and comments
- **User profiles** — update name, email, and password
- **Admin panel** — manage books and users (create, update, soft-delete)
- **SOAP API** — query books programmatically via JAX-WS endpoint

## Tech Stack

| Layer | Technology |
|---|---|
| View | JSF 2.3 (Mojarra), Facelets, PrimeFaces 12 |
| CDI | Weld 3.1 (on Tomcat) |
| Persistence | JPA 2.2, EclipseLink 2.7 |
| Database | MySQL 8.0 |
| Security | BCrypt (jBCrypt 0.4) |
| Build | Maven, Java 11 |
| Server | Apache Tomcat 9+ |

## Prerequisites

- Java 11+
- Maven 3.6+
- MySQL 8.0+
- Apache Tomcat 9+

## Database Setup

1. Create the MySQL database:

```sql
CREATE DATABASE advjava_project;
```

2. Create the tables:

```sql
USE advjava_project;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    type VARCHAR(50) NOT NULL,
    deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    publishing_house VARCHAR(255) NOT NULL,
    publication_year VARCHAR(50) NOT NULL,
    genre VARCHAR(100) NOT NULL,
    date_added VARCHAR(50) NOT NULL,
    synopsis VARCHAR(1000),
    thumbnail VARCHAR(500),
    deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE reviews (
    reviewer_id INT NOT NULL,
    book_id INT NOT NULL,
    review_star INT,
    comment VARCHAR(255),
    PRIMARY KEY (reviewer_id, book_id),
    FOREIGN KEY (reviewer_id) REFERENCES users(id),
    FOREIGN KEY (book_id) REFERENCES books(id)
);
```

3. Insert an admin user:

```sql
INSERT INTO users (name, surname, email, password, type)
VALUES ('Admin', 'User', 'admin@example.com', 'admin123', 'admin');
```

> **Note:** Newly created users via the app will have BCrypt-hashed passwords. Existing plain-text passwords still work (the app auto-detects the format).

## Build & Deploy

```bash
# Compile
mvn clean compile

# Package WAR
mvn clean package
```

Deploy `target/FinalAdvJavaProject.war` to Tomcat's `webapps/` directory.

The application will be available at: `http://localhost:8080/FinalAdvJavaProject/faces/index.xhtml`

## Configuration

Database connection is configured in `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="javax.persistence.jdbc.url"
          value="jdbc:mysql://localhost:3306/advjava_project?serverTimezone=UTC"/>
<property name="javax.persistence.jdbc.user" value="root"/>
<property name="javax.persistence.jdbc.password" value="root"/>
```

## Project Structure

```
src/main/
├── java/
│   ├── api/                  # SOAP web service
│   ├── beans/                # CDI managed beans (JSF backing beans)
│   ├── controller/           # Application-scoped controllers
│   ├── datatier/
│   │   ├── dao/              # Data access objects (AbstractDAO + implementations)
│   │   └── persistence/      # JPA entities and PersistenceUtil
│   └── util/                 # PasswordUtil, GenreList
├── resources/
│   └── META-INF/persistence.xml
└── webapp/
    ├── WEB-INF/
    │   ├── templates/layout.xhtml   # Facelets page template
    │   ├── beans.xml                # CDI config
    │   └── web.xml                  # Servlet config
    ├── resources/css/style.css      # Application styles
    ├── admin/admin-panel.xhtml      # Admin dashboard
    ├── error/                       # Error pages (404, 500, expired)
    └── *.xhtml                      # Application pages
```

## User Roles

| Role | Capabilities |
|---|---|
| **Standard** | Browse books, search, add/remove own reviews, update profile |
| **Admin** | All standard features + create/update/delete books and users |
