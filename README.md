# Task Service (Java + JUnit 5)

This project implements a simple in-memory **Task Service** for a mobile application (no database, no UI).

It includes a `Task` model with strict field validation and a `TaskService` class that supports **add**, **delete**, and **update** operations by task ID.

## Features
- Add tasks with a **unique task ID**
- Delete tasks by **task ID**
- Update task fields by **task ID**:
  - `name`
  - `description`
- Clear separation between validation logic and service logic
- Custom exception handling for missing tasks
- Full **JUnit 5** unit test coverage including:
  - Positive tests
  - Negative tests
  - Boundary tests

## Validation Rules (Task)
- `taskId`: required, max 10 characters, not updatable
- `name`: required, max 20 characters
- `description`: required, max 50 characters

## Error Handling

- `IllegalArgumentException` is used for invalid input (null, blank, too long).
- `TaskNotFoundException` is used when attempting to access or modify a task that does not exist.

## Testing Strategy

The project includes comprehensive unit testing using JUnit 5:
- Validation tests (null, blank, too long values)
- Boundary testing (exactly 10, 20, and 50 characters)
- Duplicate ID testing
- Update behavior testing
- Exception testing for invalid operations

## Tech Stack
- Java
- JUnit 5
- IntelliJ IDEA

## Files
- `Task.java`
- `TaskService.java`
- `TaskTest.java`
- `TaskServiceTest.java`

## How to Run Tests
Open the project in IntelliJ IDEA and run:
- `TaskTest`
- `TaskServiceTest`
