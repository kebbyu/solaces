# Solaces
This is a working non-production skeleton for a social media back-ends handling simple CRUD operations for Users, Posts, and Connections (where Users add each-others as friends) with barebone security setup for login and logout.

## Tech Stack
- Spring Boot
- Spring Security
- MySQL
- JDK 21

## Local Set Up
1. Create .env file in the root directory of this project.
2. .env file should be:
```
DATABASE_URL=YOUR_URL
DATABASE_USERNAME=YOUR_USERNAME
DATABASE_PASSWORD=YOUR_PASSWORD
FLYWAY_URL=YOUR_URL
FLYWAY_USER=YOUR_USERNAME
FLYWAY_PASSWORD=YOUR_PASSWORD
```
3. Run the following commands to load .env variables into your local shell:
```
set -a
source .env
set +a
```
4. localhost:8080/swagger-ui.html to view REST API documentation
