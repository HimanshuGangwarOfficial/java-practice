package dev.himanshu.collections.queue.PriorityQueue;

public class TaskSchedulerTest {
    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask("Send Email", 3);
        scheduler.addTask("Update Database", 1);
        scheduler.addTask("Process Order", 2);
        scheduler.displayTasks();
        scheduler.peekNextTask();
        scheduler.processNextTask();
        scheduler.displayTasks();
    }
}
