import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {
    @Test
    public void testTaskCreation() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        assertEquals("1", task.getTaskID());
        assertEquals("TaskName", task.getName());
        assertEquals("TaskDescription", task.getDescription());
    }

    @Test
    public void testInvalidTaskID() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "TaskName", "TaskDescription");
        });
        assertEquals("Invalid task ID", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "TaskName", "TaskDescription");
        });
        assertEquals("Invalid task ID", exception.getMessage());
    }

    @Test
    public void testInvalidTaskName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task("1", null, "TaskDescription");
        });
        assertEquals("Invalid name", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task("1", "123456789012345678901", "TaskDescription");
        });
        assertEquals("Invalid name", exception.getMessage());
    }

    @Test
    public void testInvalidTaskDescription() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task("1", "TaskName", null);
        });
        assertEquals("Invalid description", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            new Task("1", "TaskName", "123456789012345678901234567890123456789012345678901");
        });
        assertEquals("Invalid description", exception.getMessage());
    }

    @Test
    public void testSetName() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        task.setName("NewTaskName");
        assertEquals("NewTaskName", task.getName());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            task.setName(null);
        });
        assertEquals("Invalid name", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            task.setName("123456789012345678901");
        });
        assertEquals("Invalid name", exception.getMessage());
    }

    @Test
    public void testSetDescription() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        task.setDescription("NewTaskDescription");
        assertEquals("NewTaskDescription", task.getDescription());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription(null);
        });
        assertEquals("Invalid description", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            task.setDescription("123456789012345678901234567890123456789012345678901");
        });
        assertEquals("Invalid description", exception.getMessage());
    }
}
