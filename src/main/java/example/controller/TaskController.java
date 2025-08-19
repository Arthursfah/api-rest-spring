package example.controller;

import example.model.Task;
import example.model.User;
import example.repository.TaskRepo;
import example.repository.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepo taskRepository;
    private final UserRepo userRepository;

    public TaskController(TaskRepo taskRepository, UserRepo userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Task> getAllTasks(Principal principal) {
        User currentUser = userRepository.findByUsername(principal.getName()).orElseThrow();
        return taskRepository.findByUserId(currentUser.getId());
    }

    @PostMapping
    public Task createTask(@RequestBody Task task, Principal principal) {
        User currentUser = userRepository.findByUsername(principal.getName()).orElseThrow();
        task.setUser(currentUser);
        return taskRepository.save(task);
    }
    // ... métodos para PUT, DELETE, etc., também devem ser atualizados para verificar o dono da tarefa
}