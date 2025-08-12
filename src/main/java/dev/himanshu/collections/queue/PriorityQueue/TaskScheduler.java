package dev.himanshu.collections.queue.PriorityQueue;

import java.util.PriorityQueue;

public class TaskScheduler {

    static class Task implements Comparable<Task> {
        String name;
        int priority; // Lower number = higher priority

        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        @Override
        public int compareTo(Task other) {
            return Integer.compare(this.priority, other.priority);
        }

        @Override
        public String toString() {
            return name + " (priority: " + priority + ")";
        }
    }

    private PriorityQueue<Task> tasks = new PriorityQueue<>();

    public void addTask(String name, int priority) {
        tasks.offer(new Task(name, priority));
        System.out.println("Added: " + name + " (priority: " + priority + ")");
    }

    public void processNextTask() {
        Task task = tasks.poll();
        if (task != null) {
            System.out.println("Processing: " + task);
        } else {
            System.out.println("No tasks to process");
        }
    }

    public void peekNextTask() {
        Task task = tasks.peek();
        System.out.println("Next task: " + (task != null ? task : "None"));
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks");
        } else {
            System.out.println("Tasks (in priority order):");
            PriorityQueue<Task> copy = new PriorityQueue<>(tasks);
            while (!copy.isEmpty()) {
                System.out.println("- " + copy.poll());
            }
        }
    }


}
