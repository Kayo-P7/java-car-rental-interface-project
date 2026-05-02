# Java Car Rental Interface Project

## About the Project
This project was developed as part of my Java studies to practice Object-Oriented Programming (OOP), Interfaces, Dependency Injection, and Service Layer architecture.

It simulates a car rental system where the user enters vehicle information, rental start and finish dates, hourly and daily pricing, and receives a complete invoice with taxes based on Brazilian tax rules.

## Features
- Vehicle model registration
- Rental start and finish date/time input
- Duration calculation using `LocalDateTime` and `Duration`
- Hourly billing (up to 12 hours)
- Daily billing (more than 12 hours)
- Brazilian tax service
- Invoice generation:
  - Basic payment
  - Tax
  - Total payment

## Technologies Used
- Java
- OOP (Object-Oriented Programming)
- Interfaces
- Dependency Injection
- Service Layer Pattern
- Java Time API (`LocalDateTime`, `DateTimeFormatter`, `Duration`)

## Project Structure
```bash
src/
 ┣ Application/
 ┃ ┗ Program.java
 ┣ model/
 ┃ ┣ entities/
 ┃ ┃ ┣ CarRental.java
 ┃ ┃ ┣ Vehicle.java
 ┃ ┃ ┗ Invoice.java
 ┃ ┗ services/
 ┃   ┣ RentalService.java
 ┃   ┣ TaxService.java
 ┃   ┗ BrazilTaxService.java
```

## Business Rules
- Up to 12 hours → charged per hour
- More than 12 hours → charged per day
- Tax Rules:
  - Amount ≤ 100.00 → 20%
  - Amount > 100.00 → 15%

## Learning Goals
This project helped me practice:
- Class relationships
- Composition
- Interfaces
- Clean code structure
- Separation of concerns

## Author
Kayo Albuquerque
