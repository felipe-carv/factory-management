# 🏭 Factory Management System

Technical challenge developed for **Projedata**. This system manages a factory's production, optimizing the manufacturing of products based on the highest sales value to maximize profit.

🚀 **Core Technologies:**
- **Back-end:** Java 21, Spring Boot 3, Spring Data JPA, H2 Database (In-memory).
- **Front-end:** Vue.js 3 (Vite), Vue Router, Axios.
- **Testing:** JUnit 5 and Mockito for production logic validation.

⚙️ How to Run

1. Back-end
Navigate to the "factory-backend" folder and run:
./mvnw spring-boot:run
The API will be available at: http://localhost:8080

To run unit tests:
./mvnw test

2. Front-end
Navigate to the factory-frontend folder and run:

npm install
npm run dev
Access the application at: http://localhost:5173

🛠 Features
Raw Materials CRUD: Registration, editing, and deletion of industrial inputs.

Products CRUD: Management of products and their specific compositions (Bill of Materials).

💡 Production Optimization Algorithm: Suggests the ideal production plan based on current stock, prioritizing items with higher unit sales value to solve resource conflicts.

📝 Business Rules
The system follows Clean Code principles.

All variables, methods, and documentation are in English.

The optimization logic ensures that if two products require the same material, the one with the higher price is prioritized.
