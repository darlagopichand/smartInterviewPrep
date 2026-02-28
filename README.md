🚀 SmartInterviewPrep - Full Stack AI Assessment Platform
SmartInterviewPrep is an end-to-end web application designed to help students prepare for technical interviews. Built with a Spring Boot backend and a React frontend, it features a secure authentication system, a MySQL database for managing interview questions, and a responsive UI for a seamless user experience.

👤 Author
Gopichand Darla (M.Tech CSE @ VIT-AP)

Aspiring DevOps & Software Engineer

🛠️ Tech Stack
Backend
Java 21 with Spring Boot 3.2.2

Spring Data JPA & Hibernate for database management

Spring Security with BCrypt password encryption

MySQL for persistent data storage

Frontend
React.js for a dynamic user interface

Axios for API communication

CSS3 for custom styling

✨ Features
User Authentication: Secure Signup and Login using encrypted passwords.

CORS Support: Configured to allow seamless communication between the React client and Spring Boot server.

Automated Table Generation: Hibernate automatically manages database schema based on Java models.

Role-Based Structure: Designed to support "ROLE_STUDENT" and "ROLE_RECRUITER".

⚙️ Getting Started

1. Prerequisites
   Java JDK 21

Node.js & npm

MySQL Server

2. Backend Setup
   Configure your MySQL credentials in server/src/main/resources/application.properties.

Run the application via SmartInterviewApplication.java.

The server will start on http://localhost:8081.

3. Frontend Setup
   Open a terminal in the client folder.

Install dependencies: npm install axios.

Start the application: npm start.

The client will start on http://localhost:3000.

📂 Project Structure
Plaintext
smartInterviewPrep/
├── server/ # Spring Boot Backend
│ ├── src/main/java/ # Controllers, Services, Models
│ └── src/main/resources # Application Configuration
├── client/ # React Frontend
│ ├── src/components/ # Signup & Login UI
│ └── public/ # Static Assets
└── README.md
