import java.util.HashMap;
import java.util.Map;

public class TaskService {
    private Map<String, Task> tasks;

    public TaskService() {
        this.tasks = new HashMap<>();
    }

    public boolean addTask(Task task) {
        if (tasks.containsKey(task.getTaskID())) {
            return false;
        }
        tasks.put(task.getTaskID(), task);
        return true;
    }

    public boolean deleteTask(String taskID) {
        if (!tasks.containsKey(taskID)) {
            return false;
        }
        tasks.remove(taskID);
        return true;
    }

    public boolean updateTask(String taskID, String name, String description) {
        if (!tasks.containsKey(taskID)) {
            return false;
        }
        // Validate all proposed fields before replacing the stored task.
        Task updatedTask = new Task(taskID, name, description);
        tasks.put(taskID, updatedTask);
        return true;
    }

    public Task getTask(String taskID) {
        return tasks.get(taskID);
    }
}
