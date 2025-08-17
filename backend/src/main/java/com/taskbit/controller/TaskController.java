package com.taskbit.controller;

import com.taskbit.model.Task;
import com.taskbit.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {
    @Autowired
    private TaskRepository taskRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.status(201).body(savedTask);
    }

    @GetMapping
    public ResponseEntity<Task[]> getAllTasks() {
        Task[] tasks = taskRepository.findAll().toArray(new Task[0]);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/prioritized")
    public ResponseEntity<Task[]> getPrioritizedTasks() {
        Task[] tasks = taskRepository.findAll().toArray(new Task[0]);
        String flaskUrl = "http://localhost:5000/prioritize";
        try {
            Task[] prioritized = restTemplate.postForObject(flaskUrl, tasks, Task[].class);
            return ResponseEntity.ok(prioritized);
        } catch (Exception e) {
            System.err.println("Error calling Flask API: " + e.getMessage());
            return ResponseEntity.ok(tasks); // Fallback to unsorted tasks
        }
    }
}