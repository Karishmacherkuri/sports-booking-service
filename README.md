# Sports Venue Booking Service

## Tech Stack
- Java 17
- Spring Boot
- MySQL
- Docker & Docker Compose

## Features
- Venue management
- Slot creation with no overlap
- Availability checking
- Safe booking & cancellation

## Assumptions
- One booking per slot
- Slot time immutable after booking
- Cancelled bookings free slot immediately
- Single MySQL instance

## How to Run
```bash
mvn clean package
docker-compose up --build
