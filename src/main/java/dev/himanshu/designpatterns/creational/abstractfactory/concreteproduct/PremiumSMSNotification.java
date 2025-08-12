package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;

public class PremiumSMSNotification implements SMSNotification {
    @Override
    public void sendSMS() {
        System.out.println("Sending Premium SMS Notification with priority");
    }
}
