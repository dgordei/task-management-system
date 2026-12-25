package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Reset practice - step 1");
        System.out.println("Revert practice");

        TaskService taskService = new TaskService();
        System.out.println("Task Manager");

        Task firstTask = taskService.createTask("Learn Git","Study Git commands and workflows");
        Task secondTask = taskService.createTask("Practice Java", "Improve Java programming skills");

        System.out.println("All tasks:");

        for (Task t: taskService.getAllTasks()){
            System.out.println(t.getId() + ": " + t.getTitle());
            System.out.println("Description: " + t.getDescription());
        }

        System.out.println("\nFind task by ID:");

        taskService.findById(firstTask.getId())
                        .ifPresent(task -> System.out.println(task.getTitle()));

        System.out.println("\nDelete task:");

        boolean deleted = taskService.deleteTask(secondTask.getId());
        System.out.println("Task deleted: " + deleted);
    }
}
