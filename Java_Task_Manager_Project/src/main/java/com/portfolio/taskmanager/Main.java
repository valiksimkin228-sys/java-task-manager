package com.portfolio.taskmanager;

import java.util.List;
import java.util.Scanner;

public class 1Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManager taskManager = new TaskManager();

    public static void main(String[] args) {
        taskManager.loadTasks(FileStorage.loadTasks());

        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTask();
                    break;
                case "2":
                    showTasks(taskManager.getAllTasks());
                    break;
                case "3":
                    markCompleted();
                    break;
                case "4":
                    deleteTask();
                    break;
                case "5":
                    searchTasks();
                    break;
                case "6":
                    showStatistics();
                    break;
                case "0":
                    FileStorage.saveTasks(taskManager.getAllTasks());
                    running = false;
                    System.out.println("Tasks saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n==== Java Task Manager ====");
        System.out.println("1. Add task");
        System.out.println("2. Show all tasks");
        System.out.println("3. Mark task as completed");
        System.out.println("4. Delete task");
        System.out.println("5. Search tasks");
        System.out.println("6. Show statistics");
        System.out.println("0. Save and exit");
        System.out.print("Choose an option: ");
    }

    private static void addTask() {
        System.out.print("Task title: ");
        String title = scanner.nextLine();

        System.out.print("Task description: ");
        String description = scanner.nextLine();

        System.out.print("Priority (Low / Medium / High): ");
        String priority = scanner.nextLine();

        taskManager.addTask(title, description, priority);
        FileStorage.saveTasks(taskManager.getAllTasks());

        System.out.println("Task added successfully.");
    }

    private static void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void markCompleted() {
        System.out.print("Enter task ID: ");
        int id = readInt();

        if (taskManager.markTaskCompleted(id)) {
            FileStorage.saveTasks(taskManager.getAllTasks());
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private static void deleteTask() {
        System.out.print("Enter task ID: ");
        int id = readInt();

        if (taskManager.deleteTask(id)) {
            FileStorage.saveTasks(taskManager.getAllTasks());
            System.out.println("Task deleted.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private static void searchTasks() {
        System.out.print("Keyword: ");
        String keyword = scanner.nextLine();

        List<Task> results = taskManager.searchTasks(keyword);
        showTasks(results);
    }

    private static void showStatistics() {
        System.out.println("Total tasks: " + taskManager.getAllTasks().size());
        System.out.println("Active tasks: " + taskManager.countActiveTasks());
        System.out.println("Completed tasks: " + taskManager.countCompletedTasks());
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
