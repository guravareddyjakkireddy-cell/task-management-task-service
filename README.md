# Task Management Microservices Deliverables

This package contains two separate Spring Boot microservices and an architecture diagram.

## Repositories to Create on GitHub
1. `task-management-user-service`
2. `task-management-task-service`

## Services
- User Service: `http://localhost:8081`
- Task Service: `http://localhost:8082`

## Service Communication
Task Service calls User Service using REST through `RestTemplate`.

## Start Order
1. Start User Service
2. Start Task Service
3. Test APIs using Postman or browser
