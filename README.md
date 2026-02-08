# 📝 Simple Task Manager

A classic CRUD application built with **Java 21** and **Spring Boot 3**.  
Designed to demonstrate clean architecture, database integration, and Docker containerization.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)

## 🚀 Features
* **Create Tasks:** Add tasks with titles and descriptions.
* **Track Status:** Mark tasks as "Completed" or keep them "In Progress".
* **Manage Data:** Delete obsolete tasks.
* **Persistence:** All data is stored in a PostgreSQL database running in Docker.
* **UI:** Clean interface built with Thymeleaf and Bootstrap 5.

## 🛠 Tech Stack
* **Backend:** Spring Boot (Web, Data JPA)
* **Database:** PostgreSQL (via Docker Compose)
* **Frontend:** Thymeleaf template engine + Bootstrap 5
* **Build Tool:** Maven

## ⚙️ How to Run

### Prerequisites
* JDK 21 installed
* Docker & Docker Compose installed

### Steps
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_USERNAME/task-manager.git](https://github.com/YOUR_USERNAME/task-manager.git)