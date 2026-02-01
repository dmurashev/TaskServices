import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Task class.
 */
public class TaskTest {

    @Test
    void createValidTaskShouldSucceed() {
        Task task = new Task("123", "Write Code", "Implement the task service logic");

        assertEquals("123", task.getTaskId());
        assertEquals("Write Code", task.getName());
        assertEquals("Implement the task service logic", task.getDescription());
    }

    // ===== Boundary Tests =====

    @Test
    void taskIdExactly10CharactersShouldWork() {
        Task task = new Task("1234567890", "Name", "Description");
        assertEquals("1234567890", task.getTaskId());
    }

    @Test
    void nameExactly20CharactersShouldWork() {
        String name = "12345678901234567890"; // 20 chars
        Task task = new Task("1", name, "Description");
        assertEquals(name, task.getName());
    }

    @Test
    void descriptionExactly50CharactersShouldWork() {
        String description = "12345678901234567890123456789012345678901234567890"; // 50 chars
        Task task = new Task("1", "Name", description);
        assertEquals(description, task.getDescription());
    }

    // ===== Negative Tests =====

    @Test
    void taskIdTooLongShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("12345678901", "Name", "Description"));
    }

    @Test
    void taskIdNullShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task(null, "Name", "Description"));
    }

    @Test
    void nameTooLongShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("1", "ThisNiceNameIsWayTooLongToBeValid", "Description"));
    }

    @Test
    void nameNullShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("1", null, "Description"));
    }

    @Test
    void descriptionTooLongShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("1", "Name",
                        "This original description is definitely longer than fifty characters and must fail"));
    }

    @Test
    void descriptionNullShouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new Task("1", "Name", null));
    }

    @Test
    void settersShouldUpdateValidValues() {
        Task task = new Task("1", "Initial", "Initial description");

        task.setName("Updated");
        task.setDescription("Updated description");

        assertEquals("Updated", task.getName());
        assertEquals("Updated description", task.getDescription());
    }

    @Test
    void settersShouldRejectInvalidValues() {
        Task task = new Task("1", "Initial", "Initial description");

        assertThrows(IllegalArgumentException.class, () ->
                task.setName("ThisNiceNameIsWayTooLongToBeValid"));

        assertThrows(IllegalArgumentException.class, () ->
                task.setDescription("This original description is definitely longer than fifty characters and must fail"));
    }
}
