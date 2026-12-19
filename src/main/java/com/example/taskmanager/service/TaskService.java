package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TaskService {
    private final Map<Long, Task> tasks = new LinkedHashMap<>();
    private long nextId = 1;

    public Task createTask(String title, String description) {
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Task title must not be blank");
        }

        Task task = new Task(nextId++,title.trim(), description);
        tasks.put(task.getId(), task);
        return task;
    }

    public Optional<Task> findById(Long id){
        return Optional.ofNullable(tasks.get(id));
    }

    public List<Task> getAllTasks(){
        return List.copyOf(tasks.values());
    }

    public boolean deleteTask(Long id){
        return tasks.remove(id) != null;
    }
}
