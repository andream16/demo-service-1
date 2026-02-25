package com.example.todo;

import com.example.todo.client.ApiClient;
import com.example.todo.client.ApiException;
import com.example.todo.client.api.TodosApi;
import com.example.todo.client.model.CreateTodoRequest;
import com.example.todo.client.model.Todo;
import com.example.todo.client.model.UpdateTodoRequest;

import java.util.List;

/**
 * Demonstrates a full CRUD sequence against the Todo API v1.
 * Expects a running server (default: http://localhost:8080).
 * Override the base URL by passing it as the first argument.
 */
public class TodoClientDemo {

    public static void main(String[] args) throws ApiException {
        String baseUrl = args.length > 0 ? args[0] : "http://localhost:8080";

        ApiClient client = new ApiClient();
        client.updateBaseUri(baseUrl);
        TodosApi api = new TodosApi(client);

        System.out.println("=== Todo API v1 Client Demo ===");
        System.out.println("Server: " + baseUrl);
        System.out.println();

        // 1. Create a todo
        System.out.println("--- Step 1: Create todo ---");
        CreateTodoRequest createReq = new CreateTodoRequest()
                .title("Buy groceries")
                .description("Milk, eggs, bread");
        Todo created = api.createTodo(createReq);
        System.out.println("Created: " + formatTodo(created));
        System.out.println();

        Long todoId = created.getId();

        // 2. Get the created todo by ID
        System.out.println("--- Step 2: Get todo by ID ---");
        Todo fetched = api.getTodo(todoId);
        System.out.println("Fetched: " + formatTodo(fetched));
        System.out.println();

        // 3. List all todos
        System.out.println("--- Step 3: List all todos ---");
        List<Todo> todos = api.listTodos();
        System.out.println("Count: " + todos.size());
        todos.forEach(t -> System.out.println("  - " + formatTodo(t)));
        System.out.println();

        // 4. Update the todo
        System.out.println("--- Step 4: Update todo ---");
        UpdateTodoRequest updateReq = new UpdateTodoRequest()
                .title("Buy groceries and snacks")
                .completed(true);
        Todo updated = api.updateTodo(todoId, updateReq);
        System.out.println("Updated: " + formatTodo(updated));
        System.out.println();

        // 5. Get the updated todo to confirm
        System.out.println("--- Step 5: Confirm update ---");
        Todo confirmed = api.getTodo(todoId);
        System.out.println("Confirmed: " + formatTodo(confirmed));
        System.out.println();

        // 6. Delete the todo
        System.out.println("--- Step 6: Delete todo ---");
        api.deleteTodo(todoId);
        System.out.println("Deleted todo " + todoId);
        System.out.println();

        // 7. List all todos to confirm deletion
        System.out.println("--- Step 7: List todos after deletion ---");
        List<Todo> remaining = api.listTodos();
        System.out.println("Count: " + remaining.size());
        remaining.forEach(t -> System.out.println("  - " + formatTodo(t)));
        System.out.println();

        System.out.println("=== Demo complete ===");
    }

    private static String formatTodo(Todo todo) {
        return String.format("id=%d title=\"%s\" description=\"%s\" completed=%s createdAt=%s",
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.getCompleted(),
                todo.getCreatedAt());
    }
}
