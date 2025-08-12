package dev.himanshu.designpatterns.behavioral.chainofresponsibility;

public class LogProcessorTest {

    public static void main(String[] args) {

        LogProcessor logProcessor = new ErrorLogProcessor(
                new DebugLogProcessor(
                        new InfoLogProcessor(null)
                )
        );

        logProcessor.log(LogLevel.INFO, "This is an information message.");
        logProcessor.log(LogLevel.DEBUG, "This is a debug message.");
        logProcessor.log(LogLevel.ERROR, "This is an error message.");
    }
}
