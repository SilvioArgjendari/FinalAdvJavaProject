# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Book review and management web application built with JavaServer Faces (JSF) 2.3, CDI (Weld), JPA/EclipseLink, PrimeFaces, and MySQL, deployed on Apache Tomcat.

## Build System

Maven project (Java 11).

- **Build:** `mvn clean compile`
- **Clean:** `mvn clean`
- **Package WAR:** `mvn clean package` (output: `target/FinalAdvJavaProject.war`)
- **Java version:** 11

There are no automated tests.

## Architecture

Three-tier layered architecture with CDI dependency injection:

```
XHTML Views (src/main/webapp/*.xhtml) — Facelets template + PrimeFaces
    ↓
CDI Beans (beans/) — @Named, @SessionScoped/@RequestScoped/@ViewScoped
    ↓
Controllers (controller/) — @Named @ApplicationScoped, @Inject DAOs
    ↓
DAOs (datatier/dao/) — @ApplicationScoped, extend AbstractDAO<T>
    ↓
JPA Entities (datatier/persistence/entities/) — EclipseLink provider
    ↓
MySQL (advjava_project, localhost:3306)
```

### Key patterns

- **Controllers** (`BookController`, `UserController`, `ReviewController`) are CDI `@ApplicationScoped` beans that implement `IController<T>` and `@Inject` their corresponding DAOs
- **DAOs** extend `AbstractDAO<T>` which provides generic CRUD with proper EntityManager lifecycle (try/finally close, try/catch rollback + logging + rethrow)
- **BookDAO** has additional methods: `search()`, `getAverageReview()`, `getTopRated()`, `getMostRecent()`
- **ReviewDAO** has `findByUserId()`
- **UserDAO** has `authenticateUser()` with BCrypt password verification
- **PersistenceUtil** provides `EntityManager` instances from the `FinalAdvJavaProjectPU` persistence unit
- **ReviewPK** is a composite primary key class for the `Review` entity (reviewer_id + book_id)
- **Lazy deletion**: Book and User have a `deleted` boolean field; admin "delete" sets `deleted=true`
- **Password hashing**: BCrypt via `util/PasswordUtil`, with legacy plain-text fallback

### Entities and relationships

- **User** → has many **Review**s (OneToMany, LAZY fetch), has `deleted` flag
- **Book** → has many **Review**s (OneToMany, LAZY fetch), has `deleted` flag
- **Review** → belongs to one User and one Book (composite PK via `ReviewPK`)
- User types: `"admin"` and `"standard"`

## Configuration

- **Persistence:** `src/main/resources/META-INF/persistence.xml` — JPA config, MySQL JDBC (com.mysql.cj.jdbc.Driver)
- **Web:** `src/main/webapp/WEB-INF/web.xml` — FacesServlet `/faces/*`, error pages (404, 500, expired)
- **CDI:** `src/main/webapp/WEB-INF/beans.xml` — bean-discovery-mode="all"
- **Weld:** `src/main/webapp/META-INF/context.xml` — BeanManager resource for CDI on Tomcat
- **Template:** `src/main/webapp/WEB-INF/templates/layout.xhtml` — shared Facelets template
- **CSS:** `src/main/webapp/resources/css/style.css`
- **Views:** `src/main/webapp/*.xhtml` and `src/main/webapp/admin/admin-panel.xhtml`
- **Genres:** `util/GenreList.java` + `beans/GenreBean.java` provide assignment-required genre list

## SOAP Web Service

`api/BookSOAP.java` exposes a JAX-WS SOAP endpoint for querying books with filters, using `BookController.search()` and `getAverageReview()`.
