package dev.himanshu.designpatterns.behavioral.chainofresponsibility;

public class InfoLogProcessor extends LogProcessor{


    public InfoLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    @Override
    protected boolean canLog(LogLevel level) {
        return level == LogLevel.INFO;
    }

    @Override
    protected void write(String message) {
        System.out.println("INFO: " + message);
    }
}
