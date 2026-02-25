package com.example.task;

import com.example.task.client.ApiClient;
import com.example.task.client.ApiException;
import com.example.task.client.api.TasksApi;
import com.example.task.client.model.CreateTaskRequest;
import com.example.task.client.model.Task;
import com.example.task.client.model.TaskListResponse;
import com.example.task.client.model.TaskPriority;
import com.example.task.client.model.TaskResponse;
import com.example.task.client.model.TaskStatus;
import com.example.task.client.model.UpdateTaskRequest;

import java.util.List;
import java.util.UUID;

/**
 * Demonstrates a full CRUD sequence against the Task API v2.
 * Expects a running server (default: http://localhost:8080).
 * Override the base URL by passing it as the first argument.
 */
public class TaskClientDemo {

    public static void main(String[] args) throws ApiException {
        String baseUrl = args.length > 0 ? args[0] : "http://localhost:8080";

        ApiClient client = new ApiClient();
        client.updateBaseUri(baseUrl);
        TasksApi api = new TasksApi(client);

        System.out.println("=== Task API v2 Client Demo ===");
        System.out.println("Server: " + baseUrl);
        System.out.println();

        // 1. Create a task
        System.out.println("--- Step 1: Create task ---");
        CreateTaskRequest createReq = new CreateTaskRequest()
                .name("Buy groceries")
                .summary("Milk, eggs, bread")
                .priority(TaskPriority.MEDIUM);
        TaskResponse createResp = api.createTask(createReq);
        Task created = createResp.getData();
        System.out.println("Created: " + formatTask(created));
        System.out.println();

        UUID taskId = created.getId();

        // 2. Get the created task by ID
        System.out.println("--- Step 2: Get task by ID ---");
        TaskResponse getResp = api.getTask(taskId);
        Task fetched = getResp.getData();
        System.out.println("Fetched: " + formatTask(fetched));
        System.out.println();

        // 3. List tasks by status
        System.out.println("--- Step 3: List PENDING tasks ---");
        TaskListResponse listResp = api.listTasks(TaskStatus.PENDING);
        List<Task> tasks = listResp.getData();
        System.out.println("Count: " + tasks.size());
        tasks.forEach(t -> System.out.println("  - " + formatTask(t)));
        System.out.println();

        // 4. Update the task (PATCH)
        System.out.println("--- Step 4: Update task ---");
        UpdateTaskRequest updateReq = new UpdateTaskRequest()
                .name("Buy groceries and snacks")
                .status(TaskStatus.DONE)
                .priority(TaskPriority.HIGH);
        TaskResponse updateResp = api.updateTask(taskId, updateReq);
        Task updated = updateResp.getData();
        System.out.println("Updated: " + formatTask(updated));
        System.out.println();

        // 5. Get the updated task to confirm
        System.out.println("--- Step 5: Confirm update ---");
        TaskResponse confirmResp = api.getTask(taskId);
        Task confirmed = confirmResp.getData();
        System.out.println("Confirmed: " + formatTask(confirmed));
        System.out.println();

        // 6. Delete the task
        System.out.println("--- Step 6: Delete task ---");
        api.deleteTask(taskId);
        System.out.println("Deleted task " + taskId);
        System.out.println();

        // 7. List DONE tasks to confirm deletion
        System.out.println("--- Step 7: List DONE tasks after deletion ---");
        TaskListResponse remainingResp = api.listTasks(TaskStatus.DONE);
        List<Task> remaining = remainingResp.getData();
        System.out.println("Count: " + remaining.size());
        remaining.forEach(t -> System.out.println("  - " + formatTask(t)));
        System.out.println();

        System.out.println("=== Demo complete ===");
    }

    private static String formatTask(Task task) {
        return String.format("id=%s name=\"%s\" summary=\"%s\" status=%s priority=%s createdAt=%s",
                task.getId(),
                task.getName(),
                task.getSummary(),
                task.getStatus(),
                task.getPriority(),
                task.getMetadata() != null ? task.getMetadata().getCreatedAt() : "N/A");
    }
}
