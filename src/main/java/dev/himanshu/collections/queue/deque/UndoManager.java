package dev.himanshu.collections.queue.deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoManager {
    private Deque<String> actions = new ArrayDeque<>();
    private int maxSize = 5; // Limit undo history

    public void addAction(String action) {
        if (actions.size() >= maxSize) {
            actions.pollLast(); // Remove oldest if full
        }
        actions.push(action); // Add to head (stack)
        System.out.println("Added action: " + action);
    }

    public void undo() {
        String action = actions.pollFirst(); // Remove head
        if (action != null) {
            System.out.println("Undid: " + action);
        } else {
            System.out.println("No actions to undo");
        }
    }

    public void peekLastAction() {
        String action = actions.peekFirst();
        System.out.println("Last action: " + (action != null ? action : "None"));
    }

    public void displayActions() {
        if (actions.isEmpty()) {
            System.out.println("No actions");
        } else {
            System.out.println("Action history (most recent first):");
            actions.forEach(action -> System.out.println("- " + action));
        }
    }


}
