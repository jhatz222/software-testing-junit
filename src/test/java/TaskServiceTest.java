import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    private TaskService taskService;

    @BeforeEach
    public void setUp() {
        taskService = new TaskService();
    }

    @Test
    public void testAddTask() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        assertTrue(taskService.addTask(task));
        assertEquals(task, taskService.getTask("1"));
    }

    @Test
    public void testAddDuplicateTask() {
        Task task1 = new Task("1", "TaskName1", "TaskDescription1");
        Task task2 = new Task("1", "TaskName2", "TaskDescription2");
        taskService.addTask(task1);
        assertFalse(taskService.addTask(task2));
    }

    @Test
    public void testDeleteTask() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        taskService.addTask(task);
        assertTrue(taskService.deleteTask("1"));
        assertNull(taskService.getTask("1"));
    }

    @Test
    public void testUpdateTask() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        taskService.addTask(task);
        assertTrue(taskService.updateTask("1", "NewTaskName", "NewTaskDescription"));
        Task updatedTask = taskService.getTask("1");
        assertEquals("NewTaskName", updatedTask.getName());
        assertEquals("NewTaskDescription", updatedTask.getDescription());
    }

    @Test
    public void testUpdateNonexistentTask() {
        assertFalse(taskService.updateTask("2", "NewTaskName", "NewTaskDescription"));
    }

    @Test
    public void testDeleteNonexistentTask() {
        assertFalse(taskService.deleteTask("2"));
    }

    @Test
    public void testAddTaskWithInvalidID() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task(null, "TaskName", "TaskDescription"));
        });
        assertEquals("Invalid task ID", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task("12345678901", "TaskName", "TaskDescription"));
        });
        assertEquals("Invalid task ID", exception.getMessage());
    }

    @Test
    public void testAddTaskWithInvalidName() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task("1", null, "TaskDescription"));
        });
        assertEquals("Invalid name", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task("1", "123456789012345678901", "TaskDescription"));
        });
        assertEquals("Invalid name", exception.getMessage());
    }

    @Test
    public void testAddTaskWithInvalidDescription() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task("1", "TaskName", null));
        });
        assertEquals("Invalid description", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask(new Task("1", "TaskName", "123456789012345678901234567890123456789012345678901"));
        });
        assertEquals("Invalid description", exception.getMessage());
    }

    @Test
    public void testUpdateTaskWithInvalidName() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        taskService.addTask(task);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTask("1", null, "NewTaskDescription");
        });
        assertEquals("Invalid name", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTask("1", "123456789012345678901", "NewTaskDescription");
        });
        assertEquals("Invalid name", exception.getMessage());
    }

    @Test
    public void testUpdateTaskWithInvalidDescription() {
        Task task = new Task("1", "TaskName", "TaskDescription");
        taskService.addTask(task);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTask("1", "NewTaskName", null);
        });
        assertEquals("Invalid description", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.updateTask("1", "NewTaskName", "123456789012345678901234567890123456789012345678901");
        });
        assertEquals("Invalid description", exception.getMessage());
    }
}
