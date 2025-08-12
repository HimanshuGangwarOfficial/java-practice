package dev.himanshu.designpatterns.behavioral.chainofresponsibility;

public class ErrorLogProcessor extends LogProcessor{


    public ErrorLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    protected boolean canLog(LogLevel level) {
        return level == LogLevel.ERROR;
    }

    @Override
    protected void write(String message) {
        System.err.println("ERROR: " + message);
    }
}
