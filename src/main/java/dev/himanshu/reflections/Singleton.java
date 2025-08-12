package dev.himanshu.reflections;

public class Singleton {

    // private constructor
    private Singleton() {
        // protect against reflection
        if (SingletonHelper.INSTANCE != null) {
            throw new RuntimeException("Use getInstance() method to get the singleton instance");
        }
    }

    // static inner class - loaded only when getInstance is called
    private static class SingletonHelper {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return SingletonHelper.INSTANCE;
    }

    // To demonstrate: simple method
    public void showMessage() {
        System.out.println("Singleton says hello!");
    }

    // protect against deserialization
    protected Object readResolve() {
        return getInstance();
    }

    // protect against cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning not allowed for singleton");
    }
}
