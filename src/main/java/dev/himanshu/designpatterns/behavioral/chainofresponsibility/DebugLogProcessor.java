package dev.himanshu.designpatterns.behavioral.chainofresponsibility;

public class DebugLogProcessor extends LogProcessor{

    public DebugLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    protected boolean canLog(LogLevel level) {
        return level == LogLevel.DEBUG;
    }

    @Override
    protected void write(String message) {
        System.out.println("DEBUG: " + message);
    }
}
