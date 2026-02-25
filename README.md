# Todo API v1 Client Demo

Java client for the Todo API v1, generated from `specs/todo-api-v1.yaml`. Runs a CRUD sequence against a live server.

## Prerequisites

- Java 17+
- Maven 3.8+
- A running Todo API server on `http://localhost:8080`

## Build

```sh
mvn clean compile
```

## Run

```sh
mvn exec:java -Dexec.mainClass=com.example.todo.TodoClientDemo
```

Override the server URL:

```sh
mvn exec:java -Dexec.mainClass=com.example.todo.TodoClientDemo -Dexec.args="http://other-host:9090"
```
