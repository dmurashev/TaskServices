/**
 * Task model that stores task data and validates required rules.
 */
public class Task {

    private final String taskId; // Not updatable
    private String name;
    private String description;

    public Task(String taskId, String name, String description) {
        validateTaskId(taskId);
        validateName(name);
        validateDescription(description);

        this.taskId = taskId.trim();
        this.name = name.trim();
        this.description = description.trim();
    }

    // Getters
    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // Setters (only allowed fields)
    public void setName(String name) {
        validateName(name);
        this.name = name.trim();
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description.trim();
    }

    // Validation methods

    private void validateTaskId(String taskId) {
        if (taskId == null || taskId.isBlank()) {
            throw new IllegalArgumentException("Task ID cannot be null or blank.");
        }
        if (taskId.trim().length() > 10) {
            throw new IllegalArgumentException("Task ID cannot be longer than 10 characters.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        if (name.trim().length() > 20) {
            throw new IllegalArgumentException("Name cannot be longer than 20 characters.");
        }
    }

    private void validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank.");
        }
        if (description.trim().length() > 50) {
            throw new IllegalArgumentException("Description cannot be longer than 50 characters.");
        }
    }
}
