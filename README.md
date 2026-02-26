# 🍽 Recipe Management System – Spring Boot Project

## 📌 Project Overview

This is a backend REST API project built using **Spring Boot** and **MySQL**.

The application loads recipe data from a JSON file and stores it in a MySQL database.  
Users can perform CRUD operations (Create, Read, Update, Delete) using REST APIs.

This project demonstrates backend development using Java and Spring Boot with proper layered architecture.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 3
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Jackson (JSON Parsing)

---

## 🏗 Project Architecture

The project follows a layered architecture:

```
controller → service → repository → database
```

### 📂 Package Structure

```
com.example.springapp
│
├── controller      → REST API endpoints
├── service         → Business logic
├── repository      → JPA repository interfaces
├── model           → Entity classes
├── config          → Data loader configuration
```

---

## 📊 Database Design

### Recipe Table
- id
- title
- cuisine
- description
- prep_time
- cook_time
- total_time
- rating
- serves

### Nutrients Table
- id
- calories
- carbohydrateContent
- proteinContent
- fatContent

Relationship:
- One Recipe → One Nutrients (One-to-One mapping)

---

## 📥 Data Loading

- Recipes are loaded from `recipes.json`
- Data is parsed using Jackson
- Data is inserted into MySQL automatically on application startup

---

## 🔥 REST API Endpoints

### Get All Recipes
```
GET /recipes
```

### Get Top Rated Recipes
```
GET /recipes/top?limit=5
```

### Get Recipe By ID
```
GET /recipes/{id}
```

### Create Recipe
```
POST /recipes
```

### Update Recipe
```
PUT /recipes/{id}
```

### Delete Recipe
```
DELETE /recipes/{id}
```

---

## ⚙ How to Run the Project

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Run:

```
mvn spring-boot:run
```

Application runs on:

```
http://localhost:8081
```

---

## 🎯 Key Features

✔ JSON to Database parsing  
✔ Validation using Jakarta Validation  
✔ Exception handling  
✔ Clean layered architecture  
✔ MySQL integration  
✔ RESTful API design  

---

## 👨‍💻 Author

Narendran V  
Java Backend Developer (Spring Boot)
