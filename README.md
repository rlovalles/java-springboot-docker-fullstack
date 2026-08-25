# Landon Hotel — Full-Stack Booking App

A full-stack hotel booking application built with Angular and Java/Spring Boot, containerized with Docker.

## Tech Stack
- **Frontend:** Angular, TypeScript
- **Backend:** Java, Spring Boot, Hibernate
- **Deployment:** Docker

## Features
- Room reservation system with check-in/check-out functionality
- Bilingual support (English & French)
- Multithreaded request handling
- REST API connecting front end to back end
- Consistent deployment via Docker container

## How to Run
1. Clone this repository
2. Open the project in IntelliJ
3. Build the Docker image: `docker build -t d387-sample-code .`
4. Run the container: `docker run -d --name landon -p 8080:8080 d387-sample-code`
5. Open your browser at `http://localhost:8080`

## What I Learned
The biggest technical challenge was getting Docker networking configured correctly so the containerized Spring Boot backend could communicate reliably across service boundaries. Working through that, along with the UTC offset logic for the bilingual time zone display, solidified my understanding of how deployment environment decisions affect application behavior.
