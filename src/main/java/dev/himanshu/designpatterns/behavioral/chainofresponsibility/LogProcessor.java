package dev.himanshu.designpatterns.behavioral.chainofresponsibility;

public abstract class LogProcessor {
    protected LogProcessor nextProcessor;

    public LogProcessor(LogProcessor nextProcessor) {
        this.nextProcessor = nextProcessor;
    }

    public void log(LogLevel level, String message) {
        if (canLog(level)) {
            write(message);
            return ; // Stop the chain here
        }

        if (nextProcessor != null) {
            nextProcessor.log(level, message);
        }

    }

    protected abstract boolean canLog(LogLevel level);
    protected abstract void write(String message);
}
