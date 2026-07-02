package assignment.Service;

import assignment.Dto.taskrequest;
import assignment.Entity.Task;
import assignment.Entity.User;
import assignment.Repo.TaskRepo;
import assignment.Repo.UserRepo;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class TaskService {
    private final TaskRepo taskRepo;
    private final UserRepo userRepo;
    public void createTask(taskrequest request, String userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setUser(user);

        taskRepo.save(task);
    }

    public void deleteTask(String id, String userId) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getId().equals(userId)) {
            throw new RuntimeException("You are not authorized to delete this task");
        }

        taskRepo.delete(task);
    }

    public List<Task> getMyTasks(String userId) {

        return taskRepo.findByUserId(userId);
    }

    public List<Task> getAllTasks() {

        return taskRepo.findAll();
    }
    public void deleteAnyTask(String id) {

        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found"));

        taskRepo.delete(task);
    }
}
