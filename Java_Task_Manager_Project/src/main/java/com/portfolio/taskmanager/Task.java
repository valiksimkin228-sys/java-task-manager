package com.portfolio.taskmanager;

import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private String description;
    private String priority;
    private boolean completed;
    private LocalDate createdAt;

    public Task(int id, String title, String description, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = false;
        this.createdAt = LocalDate.now();
    }

    public Task(int id, String title, String description, String priority, boolean completed, LocalDate createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public String toFileString() {
        return id + ";" + escape(title) + ";" + escape(description) + ";" + priority + ";" + completed + ";" + createdAt;
    }

    public static Task fromFileString(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid task line: " + line);
        }

        return new Task(
                Integer.parseInt(parts[0]),
                unescape(parts[1]),
                unescape(parts[2]),
                parts[3],
                Boolean.parseBoolean(parts[4]),
                LocalDate.parse(parts[5])
        );
    }

    private static String escape(String text) {
        return text.replace(";", ",");
    }

    private static String unescape(String text) {
        return text;
    }

    @Override
    public String toString() {
        String status = completed ? "Completed" : "Active";
        return "[" + id + "] " + title +
                "\nDescription: " + description +
                "\nPriority: " + priority +
                "\nStatus: " + status +
                "\nCreated: " + createdAt + "\n";
    }
}
