package taskmanagement.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import taskmanagement.model.Task;
import taskmanagement.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(String title, String description, String username) {
        return taskRepository.save(new Task(title, description, username));
    }

    public List<Task> getAllTasks(String author) {
        Sort sort = Sort.by(Sort.Direction.DESC, "id");
        if (author == null) return taskRepository.findAll(sort);
        return taskRepository.findByAuthor(author.toLowerCase(), sort);
    }
}
