package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;

public class BasicSMSNotification implements SMSNotification {
    @Override
    public void sendSMS() {
        System.out.println("Sending Basic SMS Notification");
    }
}
