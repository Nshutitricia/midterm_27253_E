# CanteenFlow - Mid-Term Exam Project

## Overview
CanteenFlow is a Spring Boot REST API for managing a university canteen workflow.
It helps reduce queues by letting students:
- register with their location
- browse menu items
- place orders
- pay using a wallet balance
- track order and item status

## What This Project Does
- Manages hierarchical locations using one table (`Location`) with parent-child structure:
  - PROVINCE -> DISTRICT -> SECTOR -> CELL -> VILLAGE
- Registers users and automatically creates a wallet for each user
- Supports menu item management (add, update, status update, delete)
- Supports order placement and order status updates
- Supports sorting and pagination for users, menu items, and orders
- Supports searching users by province name or province code

## Relationships Implemented
- One-to-One: `User` <-> `Wallet`
- One-to-Many: `Location` -> `User`, `User` -> `Order`
- Many-to-Many: `Order` <-> `MenuItem` (via `order_menu_items`)
- Self-reference: `Location` -> `Location` (parent-child hierarchy)

## ERD
- [View ERD on dbdiagram.io](https://dbdiagram.io/d/69a840bca3f0aa31e1cd6671)

## Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Run the Project
1. Configure database in `src/main/resources/application.properties`
2. Start the app:
   - Windows: `./mvnw spring-boot:run`
3. Default server port: `8081`

## Main API Areas
- Location management
- User management
- Wallet operations
- Menu management
- Order management
