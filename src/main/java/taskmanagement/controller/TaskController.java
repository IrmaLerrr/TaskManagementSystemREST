package taskmanagement.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import taskmanagement.service.TaskService;

@RestController
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping(path = "api/tasks")
    public ResponseEntity<?> register(@AuthenticationPrincipal UserDetails details,
                                      @Valid @RequestBody CreateTaskRequest request) {
        String username = details.getUsername().toLowerCase();
        return ResponseEntity.ok()
                .body(taskService.createTask(request.title(), request.description(), username));
    }

    @GetMapping(path = "api/tasks")
    public ResponseEntity<?> getTask(@AuthenticationPrincipal UserDetails details,
                                     @RequestParam(required = false) String author) {
        return ResponseEntity.ok().body(taskService.getAllTasks(author));
    }

    public record CreateTaskRequest(
            @NotBlank(message = "Title is required")
            String title,
            @NotBlank(message = "Description is required")
            String description
    ) {
    }
}
