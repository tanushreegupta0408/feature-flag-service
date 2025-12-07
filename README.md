# Feature Flag Service ⚙️

[![Java](https://img.shields.io/badge/Java-17-orange)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)]()
[![Build](https://img.shields.io/badge/Build-Maven-blue)]()

A lightweight **feature flag service** built with **Java + Spring Boot**, supporting:
- CRUD APIs for feature flags
- Percentage-based rollouts (e.g. enable feature for 20% of users)
- User-level flag evaluation using hash-based bucketing
- H2 in-memory database via Spring Data JPA

# Feature Flag Service

A simple **Feature Flag Service** built with **Java + Spring Boot** that lets you:

- Create and manage feature flags
- Control rollout percentage (e.g., enable feature for 20% of users)
- Evaluate whether a feature is ON/OFF for a given user
- Store flags in an in-memory H2 database

This is a backend-focused project suitable for showcasing Java/Spring Boot skills on a resume or GitHub.

---

## 🚀 Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Database:** H2 (in-memory)
- **ORM:** Spring Data JPA / Hibernate
- **Container (optional):** Docker (can be added later)

---

## ⚙️ Running the Application

### Prerequisites

- Java 17+ installed
- Maven installed (or use the wrapper if you add it)
- IDE: Spring Tool Suite / IntelliJ / Eclipse (optional)

### Run using Maven

From the project root:

```bash
mvn spring-boot:run
