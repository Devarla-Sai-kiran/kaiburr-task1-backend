# Kaiburr Task 1 Backend

**Author:** Devarla Sai Kiran  
**Date:** Friday, September 26, 2025

This project is a Java Spring Boot REST API for managing and executing shell command tasks. It allows users to create, search, delete, and run tasks, with all data stored in MongoDB. Each task can have multiple executions, and the API provides endpoints for all major operations.

## Setup Instructions

1. **Prerequisites:**
   - Java 17 or higher
   - Maven
   - MongoDB running locally (default: `mongodb://localhost:27017`)

2. **Install dependencies and build:**
    mvn clean install

3. **Run the application:**
    mvn spring-boot:run

4. **Configuration:**
    - If your MongoDB is not running on the default port, update the connection string in `src/main/resources/application.properties`.

## API Endpoints

- **GET /tasks**: List all tasks
- **GET /tasks/{id}**: Get a single task by ID
- **PUT /tasks**: Create or update a task (validates shell command)
- **DELETE /tasks/{id}**: Delete a task by ID
- **GET /tasks/search?name=XYZ**: Find tasks by name substring
- **PUT /tasks/{id}/executions**: Run the shell command for a task and log the execution

## Screenshots

### Creating a Task
![Create Task](screenshots/create_new_task.jpg)

### Validating Command
![Create Task](screenshots/validating_the_command.jpg)

### Getting All Tasks
![Get Tasks](screenshots/get_all_tasks.jpg)

### Getting a Task by id
![Get Tasks](screenshots/get_task_by_id.jpg)

### Deleting a Task
![Delete Task](screenshots/delete_task_by_id.jpg)

### Running a Command
![Run Command](screenshots/execute_task.jpg)

### Searching a Task
![Run Command](screenshots/search_a_task.jpg)

### Task Objects Stored in MongoDB Database
![Run Command](screenshots/tasks_stored_in_mongodb.jpg)




