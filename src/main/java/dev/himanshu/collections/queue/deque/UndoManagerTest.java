package dev.himanshu.collections.queue.deque;

public class UndoManagerTest {
    public static void main(String[] args) {
        UndoManager manager = new UndoManager();
        manager.addAction("Type 'Hello'");
        manager.addAction("Bold text");
        manager.addAction("Insert image");
        manager.displayActions();
        manager.undo();
        manager.peekLastAction();
        manager.displayActions();
    }
}
