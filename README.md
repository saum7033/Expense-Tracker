# 💰 Expense Tracker App

A full-stack Expense Tracker application built using Spring Boot (Backend) and React (Frontend). It helps users manage daily expenses, categorize them, filter by month/category, and view expense summaries.

## 🧰 Prerequisites
- Java 17+
- Maven 3+
- Node.js 18+
- PostgreSQL / MySQL
- Git

## 🚀 Tech Stack

Backend: Spring Boot, Spring Data JPA, Hibernate, REST APIs, Maven  
Frontend: React (Vite), Axios, JavaScript, HTML/CSS

## 📁 Project Structure

expense-tracker/
├── backend/
│   ├── controller/
│   ├── service/
│   ├── service/impl/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── config/
│   └── exception/
└── expense-frontend/
    ├── src/
    ├── pages/
    ├── components/
    └── api/

## 🗄️ Database Setup

CREATE DATABASE expense_db;

## ⚙️ Backend Setup

spring.datasource.url=jdbc:postgresql://localhost:5432/expense_db
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

Run backend:
mvn clean install
mvn spring-boot:run

Backend runs at:
http://localhost:8080

## 🌐 Frontend Setup

cd expense-frontend
npm install
npm run dev

Frontend runs at:
http://localhost:5173

## 🌍 Base API URL
http://localhost:8080/api

## 📡 API Endpoints

Categories:
GET    /categories
POST   /categories
PUT    /categories/{id}
DELETE /categories/{id}

Expenses:
GET    /expenses
GET    /expenses/{id}
POST   /expenses
PUT    /expenses/{id}
DELETE /expenses/{id}
GET    /expenses/summary?month=YYYY-MM

## 📦 Sample Request

POST /api/expenses
{
  "description": "Milk and Bread",
  "amount": 120.50,
  "date": "2026-05-12",
  "categoryId": 1
}

## 🌱 Sample Seed Data

INSERT INTO category (name) VALUES ('Food'), ('Travel'), ('Shopping');

## ⚠️ Notes
- Backend runs on port 8080
- Frontend runs on 5173
- Category must exist before adding expense
- Enable CORS for frontend communication