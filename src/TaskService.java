import java.util.HashMap;
import java.util.Map;

/**
 * In-memory service for managing Task objects by taskId.
 */
public class TaskService {

    private final Map<String, Task> tasks = new HashMap<>();

    // Add task
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }

        String id = task.getTaskId();

        if (tasks.containsKey(id)) {
            throw new IllegalArgumentException("Task ID already exists: " + id);
        }

        tasks.put(id, task);
    }

    // Delete task
    public void deleteTask(String taskId) {
        if (taskId == null || taskId.isBlank()) {
            throw new IllegalArgumentException("Task ID cannot be null or blank.");
        }

        if (!tasks.containsKey(taskId)) {
            throw new TaskNotFoundException("Task ID not found: " + taskId);
        }

        tasks.remove(taskId);
    }

    // Update fields
    public void updateName(String taskId, String newName) {
        Task task = getTaskByIdOrThrow(taskId);
        task.setName(newName);
    }

    public void updateDescription(String taskId, String newDescription) {
        Task task = getTaskByIdOrThrow(taskId);
        task.setDescription(newDescription);
    }

    // Helper
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }

    private Task getTaskByIdOrThrow(String taskId) {
        if (taskId == null || taskId.isBlank()) {
            throw new IllegalArgumentException("Task ID cannot be null or blank.");
        }

        Task task = tasks.get(taskId);

        if (task == null) {
            throw new TaskNotFoundException("Task ID not found: " + taskId);
        }

        return task;
    }

    // Custom exception (kept inside same file per submission rules)
    public static class TaskNotFoundException extends RuntimeException {
        public TaskNotFoundException(String message) {
            super(message);
        }
    }
}
