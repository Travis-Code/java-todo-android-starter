package com.example.todo.core;

import java.util.ArrayList;
import java.util.List;

public class TodoManager {
    private final List<Task> tasks;
    private int nextId;

    public TodoManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    public Task addTask(String title) {
        String trimmedTitle = title == null ? "" : title.trim();
        if (trimmedTitle.isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        Task task = new Task(nextId++, trimmedTitle);
        tasks.add(task);
        return task;
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public boolean markTaskCompleted(int id) {
        Task task = findById(id);
        if (task == null) {
            return false;
        }
        task.markCompleted();
        return true;
    }

    public boolean removeTask(int id) {
        Task task = findById(id);
        if (task == null) {
            return false;
        }
        tasks.remove(task);
        return true;
    }

    private Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}
