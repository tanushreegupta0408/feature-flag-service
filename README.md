# Feature Flag Service ⚙️

[![Java](https://img.shields.io/badge/Java-17-orange)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)]()
[![Build](https://img.shields.io/badge/Build-Maven-blue)]()

## 🎯 Real-World Use Case

### 📱 Progressive Rollout for a New Dashboard Feature

Your product team wants to release a new analytics dashboard. Instead of pushing it to every user at once, you can:

1. Create a flag: `new-dashboard`
2. Set rollout percentage → **20%**
3. Let your frontend/backend query:
4. 4. Only 20% of users see the new dashboard  
5. If something breaks → instantly disable the flag with **zero redeploy**

This allows:

- 🧪 Safe testing in production  
- 🔄 Gradual rollout (20% → 50% → 100%)  
- 🏃 Quick rollback  
- 🎯 A/B testing  
- 🔐 Premium-only feature gating  
- 🌍 Regional releases  

---

## 🎉 Additional Use Cases

- **A/B Testing** UI variations  
- **Dark Launching** backend APIs  
- **Premium Features** accessible only to paying subscribers  
- **QA-Only or Internal Features**  
- **Canary Releases** for risky features  
- **Geographic Rollouts** (enable US-only features first)  

---

## 📊 High-Level Architecture
            ┌──────────────────────┐
            │ Client Application   │
            │ (Web, Mobile, API)   │
            └───────┬──────────────┘
                    │
                    │  GET /api/flags/{key}
                    ▼
      ┌────────────────────────────────────┐
      │      Feature Flag Service API       │
      │                                      │
      │  - Stores all feature flags          │
      │  - Controls rollout percentage       │
      │  - Evaluates user eligibility        │
      │  - Returns flag: enabled/disabled    │
      └───────────────┬──────────────────────┘
                      │
                      ▼
      ┌──────────────────────────────────────┐
      │     Flag Storage (H2/Postgres)       │
      │   id | key | description | %         │
      └──────────────────────────────────────┘

**Workflow Diagram**

    ┌─────────────────────────┐
    │  User opens dashboard  │
    └─────────────┬──────────┘
                  │
                  ▼
 ┌─────────────────────────────────┐
 │ Client requests flag value      │
 │ GET /api/flags/new-dashboard    │
 └─────────────────┬───────────────┘
                   │
                   ▼
 ┌────────────────────────────────────────────┐
 │ Feature Flag Service checks:               │
 │  • Is flag enabled?                        │
 │  • What is rollout percentage?             │
 │  • Should this user get the feature?       │
 └─────────────────┬──────────────────────────┘
                   │
                   ▼
 ┌─────────────────────────────────┐
 │ Client shows new or old UI      │
 └─────────────────────────────────┘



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
