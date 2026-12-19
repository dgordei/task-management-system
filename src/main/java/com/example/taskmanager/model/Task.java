package com.example.taskmanager.model;

public class Task {
    private final Long id;
    private final String title;
    private final String description;

    public Task(Long id, String title, String description){
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public Long getId() {
        return id;
    }
}
