package com.example.taskmanager;

import com.example.taskmanager.model.Task;

public class Main {
    public static void main(String[] args) {
        Task task = new Task(1L, "Learn Git");

        System.out.println("Task ID: " + task.getId());
        System.out.println("Task Title: " + task.getTitle());
    }
}
