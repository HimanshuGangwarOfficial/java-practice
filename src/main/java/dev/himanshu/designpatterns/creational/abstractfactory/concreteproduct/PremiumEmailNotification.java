package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;

public class PremiumEmailNotification implements EmailNotification {
    @Override
    public void sendEmail() {
        System.out.println("Sending Premium Email Notification with tracking");
    }
}
