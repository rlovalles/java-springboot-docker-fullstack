# Landon Hotel: Full-Stack Booking App

A hotel reservation app with an Angular front end and a Spring Boot back end, packaged in a single Docker image. Built for my WGU coursework from a starter template.

## Features

- Search rooms by check-in and check-out date and make reservations
- English and French welcome messages, each loaded from a resource bundle on its own thread
- Room prices shown in U.S. dollars, Canadian dollars, and euros
- Time for a live presentation converted and shown in ET, MT, and UTC
- REST API with an in-memory H2 database
- Docker image that runs the whole app in one container

## Tech Stack

- **Frontend:** Angular, TypeScript
- **Backend:** Java 17, Spring Boot 2.7, Spring Data JPA, H2
- **Deployment:** Docker

## How to Run

1. Clone this repo
2. Install the front end packages: cd src/main/UI, run npm install, then cd ../../..
3. Build the jar: .\mvnw clean package -DskipTests
3. Build the image: docker build -t landon-hotel .
4. Run it: docker run -d --name landon-hotel -p 8080:8080 landon-hotel
5. Open http://localhost:8080

## Screenshots

## Screenshots

![Running in Docker, with welcome messages on separate threads](screenshots/docker-landon-hotel.png)
![Room prices in three currencies](screenshots/landon-hotel-checkin-checkout.png)