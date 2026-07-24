# JPA Internship Management System

A Spring Boot application that demonstrates how to build an Internship Management System using **Spring Data JPA**, **Hibernate**, and **PostgreSQL**.
The project models relationships between interns, mentors, tracks, projects, and submissions while showcasing common JPA features such as entity mapping, repository queries,
transactions, and database constraints.

## Features

* Manage interns, mentors, tracks, projects, and submissions.
* Demonstrates JPA entity relationships:

  * `@OneToMany`
  * `@ManyToOne`
  * `@ManyToMany` (through an explicit join entity)
* Uses Spring Data JPA derived query methods.
* DTO (Data Transfer Object).
* Custom JPQL queries with `@Query`.
* Transaction management using `@Transactional`.
* Lazy loading for entity associations.
* Database constraints:

  * Primary Keys
  * Composite Primary Keys
  * Foreign Keys
  * Unique Constraints
  * Check Constraints
  * Indexes
* Repository methods for searching, filtering, and counting entities.
* Notes And tasks Q.A

## Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Maven
* JUnit 5

## Project Structure

```text
src
├── main
│   ├── java
│   │   ├── dto
│   │   ├── entity
│   │   ├── repository
│   │   ├── service
│   │   ├── runner
│   │   └── notes+QA 
│   └── resources
│       └── application.yaml
│       
└── test
    └── java
```


### Clone the Repository

```bash
git clone https://github.com/Almo3tasem200/JPA-Internship-Management-System.git

```
```
cd JPA-Internship-Management-System

```

### Configure the Database

Update `src/main/resources/application.yaml` with your PostgreSQL credentials.

Example:

```properties
spring:
  application:
    name: JPA Internship Management System
  datasource:
    url: jdbc:postgresql://localhost:5432/internship_db
      username: your_username
        password: your_password
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true

```

### Run the Application

```bash
mvn spring-boot:run
```

or run the main Spring Boot application class from your IDE.

## Learning Objectives

This project demonstrates how to:

* Design relational database models using JPA.
* Map SQL constraints to JPA annotations.
* Write efficient Spring Data repository methods.
* Work with JPQL queries.
* Manage transactions.
* Model many-to-many relationships using an explicit join entity.
* Validate entity data before persistence.
* Improve query performance through database indexing.

## Author

**Almoatasem Elemam**
