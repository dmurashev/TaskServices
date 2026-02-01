import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TaskService.
 */
public class TaskServiceTest {

    @Test
    void addTaskShouldStoreTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Task1", "Description1");

        service.addTask(task);

        assertNotNull(service.getTask("1"));
    }

    @Test
    void addDuplicateIdShouldThrow() {
        TaskService service = new TaskService();
        Task t1 = new Task("1", "Task1", "Description1");
        Task t2 = new Task("1", "Task2", "Description2");

        service.addTask(t1);

        assertThrows(IllegalArgumentException.class, () ->
                service.addTask(t2));
    }

    @Test
    void deleteTaskShouldRemoveTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Task1", "Description1");

        service.addTask(task);
        service.deleteTask("1");

        assertNull(service.getTask("1"));
    }

    @Test
    void deleteNonExistingTaskShouldThrow() {
        TaskService service = new TaskService();

        assertThrows(TaskService.TaskNotFoundException.class, () ->
                service.deleteTask("999"));
    }

    @Test
    void updateNameShouldWork() {
        TaskService service = new TaskService();
        service.addTask(new Task("1", "Task1", "Description1"));

        service.updateName("1", "Updated");

        assertEquals("Updated", service.getTask("1").getName());
    }

    @Test
    void updateDescriptionShouldWork() {
        TaskService service = new TaskService();
        service.addTask(new Task("1", "Task1", "Description1"));

        service.updateDescription("1", "Updated description");

        assertEquals("Updated description", service.getTask("1").getDescription());
    }

    @Test
    void updateNonExistingTaskShouldThrow() {
        TaskService service = new TaskService();

        assertThrows(TaskService.TaskNotFoundException.class, () ->
                service.updateName("999", "Test"));

        assertThrows(TaskService.TaskNotFoundException.class, () ->
                service.updateDescription("999", "Test"));
    }

    @Test
    void updateWithInvalidValuesShouldThrow() {
        TaskService service = new TaskService();
        service.addTask(new Task("1", "Task1", "Description1"));

        assertThrows(IllegalArgumentException.class, () ->
                service.updateName("1", "ThisPrettyNameIsWayTooLongToBeValid"));

        assertThrows(IllegalArgumentException.class, () ->
                service.updateDescription("1",
                        "This meaningful description is definitely longer than fifty characters and must fail"));
    }
}
