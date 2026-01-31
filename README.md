# flight-reservation-system
This project is a console-based Flight Reservation System developed in Java that simulates a real-world airline booking workflow. The application allows users to search for flights, book seats, and manage reservations using in-memory data storage. It is designed to demonstrate object-oriented design, service-layer validation, and test-driven development.

Key Features
Search available flights by destination and travel date
Book flights with seat availability validation
Prevents overbooking by enforcing seat limits
View all reservations for a customer

Technical Design
Language: Java (Java 17)
Build Tool: Maven
Testing Framework: JUnit 5
Architecture: Layered design
Model Layer: Flight, Reservation
Service Layer: FlightService (business logic)
UI Layer: Console-based App

Data Management
Uses in-memory collections (List, Map) to manage flights and reservations
No database required (suitable for demos and interviews)
Thread-safe seat booking logic to avoid data inconsistency
Key Design Decisions
Business rules (seat validation, booking rules) are handled in the service layer
Domain models are kept clean and focused on state
Input validation and error handling prevent invalid bookings
Easily extensible to REST APIs or database persistence

How to Run
mvn test
mvn package
java -cp target/flight-reservation-system-1.0.0.jar com.venkat.App

Use Case
This project demonstrates real-world backend problem-solving, making it suitable for:
Java backend interviews
System design discussions
Demonstrating clean code and testing practices
