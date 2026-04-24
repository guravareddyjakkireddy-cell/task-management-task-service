# Task Management Microservices Architecture

```mermaid
flowchart LR
    Client[Postman / Frontend Client] --> UserService[User Service\nSpring Boot\nPort 8081]
    Client --> TaskService[Task Service\nSpring Boot\nPort 8082]
    TaskService -->|REST Call using RestTemplate| UserService

    UserService --> UserData[(In-memory User Data)]
    TaskService --> TaskData[(In-memory Task Data)]
```

## Explanation
- User Service manages user data independently.
- Task Service manages task data independently.
- Task Service communicates with User Service through REST API to validate assigned users and fetch user details.
- Each service can be placed in a separate GitHub repository.

## Suggested Repositories
1. `task-management-user-service`
2. `task-management-task-service`
