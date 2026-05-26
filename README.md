# Hotel Reservation Application

Welcome to the Hotel Reservation Application! This is a simple, robust console-based Java application that provides an intuitive interface for both customers and administrators to manage hotel bookings.

## 🏨 Features

### Customer Portal
- **Create an Account:** Register securely using your email (validated with regex) and personal details.
- **Find and Reserve Rooms:** Search for available rooms by specifying your check-in and check-out dates (Format: `dd/MM/yyyy`).
- **Smart Recommendations:** If your desired dates are unavailable, our system automatically searches for rooms 7 days ahead to provide alternative options!
- **View Reservations:** Easily access all your past and upcoming reservations with your registered email.

### Administrator Portal
- **Manage Rooms:** Add new single or double rooms. Choose between paid rooms (priced in ₹) or completely free promotional rooms.
- **View Statistics:** View lists of all registered customers, available rooms, and every active reservation in the system.

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed.

### Setup and Execution
1. Clone or download the repository to your local machine.
2. Open your terminal or command prompt and navigate to the project directory:
   ```bash
   cd hotel-reservation-application-udacity-project
   ```
3. Compile the Java source files:
   ```bash
   javac src/model/*.java src/service/*.java src/api/*.java src/*.java
   ```
4. Run the application:
   ```bash
   java -cp src HotelApplication
   ```

## 🛠️ Technology Stack
- **Language:** Java
- **Data Structures:** Collections (Maps, Lists, Sets) for fast and efficient in-memory data management.
- **Architecture:** Object-Oriented Programming (Polymorphism, Encapsulation, Singleton pattern for services).

## 🌍 Localization
- **Dates:** Uses the Indian standard format `dd/MM/yyyy`.
- **Currency:** Uses the Indian Rupee symbol `₹`.

---
*Developed for the Udacity Java Developer course.*