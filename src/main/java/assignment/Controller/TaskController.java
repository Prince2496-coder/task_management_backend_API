package assignment.Controller;

import assignment.Dto.taskrequest;
import assignment.Service.TaskService;
import assignment.utils.securityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final securityUtils securityUtils;

    @PostMapping("/tasks")
    public ResponseEntity<?> createTask(@RequestBody taskrequest request) {

        String userId = securityUtils.getCurrentUserId();

        taskService.createTask(request, userId);

        return ResponseEntity.ok("Task Created");
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable String id) {

        String userId = securityUtils.getCurrentUserId();

        taskService.deleteTask(id, userId);

        return ResponseEntity.ok("Task Deleted Successfully");
    }
    @GetMapping("/tasks")
    public ResponseEntity<?> getMyTasks() {

        String userId = securityUtils.getCurrentUserId();

        return ResponseEntity.ok(taskService.getMyTasks(userId));
    }
    @GetMapping("/admin/tasks")
    public ResponseEntity<?> getAllTasks() {

        return ResponseEntity.ok(taskService.getAllTasks());
    }
    @DeleteMapping("/admin/tasks/{id}")
    public ResponseEntity<?> deleteAnyTask(@PathVariable String id) {

        taskService.deleteAnyTask(id);

        return ResponseEntity.ok("Task Deleted");
    }
}
