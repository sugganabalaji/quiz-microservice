# Quiz Microservice

The **Quiz Microservice** is responsible for managing quizzes in the application.  
It provides REST APIs to create quizzes, retrieve quiz questions, and submit answers for scoring.  
This service interacts with the **Question Microservice** to fetch questions when building quizzes.

---

## 🚀 Features
- Create quizzes dynamically based on category and number of questions
- Retrieve quiz details and associated questions
- Submit quiz answers and calculate scores
- Maintain quiz metadata (title, category, quiz ID)

---

## 🏗️ Tech Stack
- **Backend**: Java 17, Spring Boot
- **Database**: PostgreSQL/MySQL with JPA/Hibernate
- **Build Tool**: Maven

---

## 📂 Project Structure

question-microservice/
├── src/main/java/com/app/controller/   # REST Controllers
├── src/main/java/com/app/service/      # Business Logic
├── src/main/java/com/app/repository/   # JPA Repositories
├── src/main/java/com/app/entity/       # Quiz Entity
├── src/main/resources/
│    ├── application.properties         # DB & app configs
├── pom.xml
└── README.md

---

## ⚙️ Setup & Quickstart

### 1. Clone the repository
```bash
git clone https://github.com/sugganabalaji/quiz-microservice.git
cd quiz-microservice
```
### 2. Configure Database
Update src/main/resources/application.properties:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/questiondb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```
### 3. Build & Run
mvn clean install
mvn spring-boot:run
### 4. Access the APIs
Base URL: http://localhost:8080/quiz

---

##📌 API Endpoints
POST /quiz/create → create a new quiz (requires category, number of questions, and title)

GET /quiz/get/{id} → get quiz questions by quiz ID

POST /quiz/submit/{quizId} → submit quiz answers and calculate score

---

## ✅ Advantages
Independent microservice for quiz management

Can scale separately from Question microservice

Provides clean APIs for quiz creation and evaluation

---

## 👨‍💻 Author
Developed by Balaji Suggana  
Senior Software Engineer | Java/Spring | Cloud & AI Integration
