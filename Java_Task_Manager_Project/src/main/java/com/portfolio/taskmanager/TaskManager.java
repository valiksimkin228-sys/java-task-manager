package com.portfolio.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    public void loadTasks(List<Task> loadedTasks) {
        this.tasks = loadedTasks;
        this.nextId = tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    public void addTask(String title, String description, String priority) {
        Task task = new Task(nextId++, title, description, priority);
        tasks.add(task);
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public boolean markTaskCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
                return true;
            }
        }
        return false;
    }

    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    public List<Task> searchTasks(String keyword) {
        List<Task> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(lowerKeyword)) {
                result.add(task);
            }
        }
        return result;
    }

    public long countCompletedTasks() {
        return tasks.stream().filter(Task::isCompleted).count();
    }

    public long countActiveTasks() {
        return tasks.size() - countCompletedTasks();
    }
}
