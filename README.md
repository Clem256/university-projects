# University Projects

A curated monorepo gathering academic coursework, lab assignments, algorithmic exercises, and full-stack software engineering projects completed during my Bachelor's degree in Computer Science (B.U.T. Informatique).

## Repository Overview

| Directory | Stack / Technologies | Highlights |
| :--- | :--- | :--- |
| [`web/`](./web) | Angular, Vue 3, TypeScript, Node.js, Express, Prisma, PostgreSQL | Full-stack student portal (NEXUS), legacy API refactoring & testing, Vue 3 SPAs |
| [`spring-boot/`](./spring-boot) | Java, Spring Boot, Spring Security (JWT), JPA / Maven | RESTful microservices, JWT authentication, monitoring & unit testing |
| [`symfony/`](./symfony) | PHP, Symfony, Doctrine ORM, Twig, Webpack | Full-stack MVC web apps (blog platform, shopping list manager) |
| [`node/`](./node) | Node.js, Express, MongoDB, Mongoose, JWT | Native HTTP server, REST APIs, aggregation pipelines & role-based auth |
| [`php/`](./php) | PHP, MySQL / SQLite | Custom blog with admin dashboard & role management, database-backed Hangman |
| [`python/`](./python) | Python, Tkinter, Docker Compose | Graph & dynamic programming algorithms, image processing, Pac-Man, card games |
| [`java/`](./java) | Java, Swing, JavaFX, Maven | 2048 game, graph coloring, 1v1 combat simulator, GUI design patterns |
| [`kubernetes/`](./kubernetes) | Kubernetes, Docker, Prometheus, Grafana | Multi-tier app deployment (namespace, ingress, backend/frontend) & observability |
| [`system-programming/`](./system-programming) | C, Java (Threads / Sockets) | Process management (`fork`, `exec`), multithreading, client-server sockets |
| [`mobile/`](./mobile) | Android / Mobile | Daily Weather mobile application |
| [`c/`](./c) | C | Core systems and memory management coursework |

---

## Featured Projects

### Full-Stack & Web Engineering (`web/`)
- **[`web/student-portal`](./web/student-portal)** — *NEXUS Student Portal*: Full-stack academic tracking application built with **Angular**, **Node.js / Express**, **PostgreSQL**, and **Prisma ORM**. Includes OAuth2 authentication, role-based access control, survey campaigns, and Docker Compose orchestration.
- **[`web/cafe-legacy`](./web/cafe-legacy)** — *Legacy Codebase Refactoring & QA*: Restructuring of a Node.js/Express REST API into a layered architecture (`routes`, `services`, `repositories`) with **Jest / Supertest** integration tests and SonarQube static analysis.
- **[`web/vue-projects`](./web/vue-projects)** — Collection of **Vue 3 + TypeScript + Vite** applications (`holiday-project`, `shopping-project`, `timer-project`, `blog-project`).
- **[`web/software-quality-lab`](./web/software-quality-lab)** — Unit testing and software quality practices in JavaScript.

### Backend & Microservices (`spring-boot/`, `node/`, `symfony/`, `php/`)
- **[`spring-boot/jwt-auth`](./spring-boot/jwt-auth)** & **[`spring-boot/devops-api`](./spring-boot/devops-api)** — Spring Boot REST APIs implementing stateless **JWT security**, CRUD operations (`articles`, `orders`), monitoring endpoints, and JUnit tests.
- **[`node/lab01`](./node/lab01) – [`lab04`](./node/lab04)** — Progressive Node.js backend labs covering native `http`/streams, Express REST routing, **MongoDB / Mongoose** advanced filtering & aggregation pipelines, and **bcrypt + JWT** role-based security.
- **[`symfony/iut-blog`](./symfony/iut-blog)** & **[`symfony/shopping-list`](./symfony/shopping-list)** — Symfony MVC applications using Doctrine migrations, Twig templating, and Docker Compose.
- **[`php/blog`](./php/blog)** — Custom PHP/SQL blog featuring article filtering, comments, and an admin back-office.

### DevOps, Cloud & Systems (`kubernetes/`, `system-programming/`)
- **[`kubernetes/kubernetes-first-project`](./kubernetes/kubernetes-first-project)** — Kubernetes manifests (`Namespace`, `Deployment`, `Service`, `Ingress`) deploying a containerized frontend/backend stack monitored with **Prometheus** and **Grafana**.
- **[`system-programming/`](./system-programming)** — Low-level C labs (`fork`, `exec`, prime computation) and concurrent Java client-server applications (`threads`, sockets).

### Algorithms & Desktop Applications (`python/`, `java/`)
- **[`python/algorithms`](./python/algorithms)** — Graph breadth-first search, sequence alignment, dynamic programming, and greedy coin-change algorithms.
- **[`python/projects`](./python/projects)** — Image processing utilities, Pac-Man, Seven Families card game, and Dockerized Python apps.
- **[`java/projects`](./java/projects)** — GUI and algorithmic projects including **2048**, **graph coloring**, and a **1v1 simulator**.

---

## General Prerequisites

Depending on the sub-project you wish to run locally:
- **Docker & Docker Compose** (recommended for `web/student-portal`, `symfony/`, and `kubernetes/`)
- **Node.js** (v18+) & **npm**
- **Java JDK** (17+) & **Maven**
- **Python** (3.10+)
- **PHP** (8.2+) & **Composer**
