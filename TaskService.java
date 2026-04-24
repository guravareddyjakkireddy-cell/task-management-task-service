package com.example.taskservice.service;

import com.example.taskservice.client.UserClient;
import com.example.taskservice.dto.TaskResponse;
import com.example.taskservice.dto.UserDto;
import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;
    private final UserClient userClient;

    public TaskService(TaskRepository repository, UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    public List<Task> getAllTasks() { return repository.findAll(); }
    public Task getTaskById(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id)); }
    public Task createTask(Task task) {
        userClient.getUserById(task.getAssignedUserId());
        return repository.save(task);
    }
    public Task updateTask(Long id, Task task) {
        Task existing = getTaskById(id);
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());
        existing.setAssignedUserId(task.getAssignedUserId());
        return repository.save(existing);
    }
    public void deleteTask(Long id) { repository.deleteById(id); }
    public TaskResponse getTaskWithUser(Long id) {
        Task task = getTaskById(id);
        UserDto user = userClient.getUserById(task.getAssignedUserId());
        return new TaskResponse(task, user);
    }
}
