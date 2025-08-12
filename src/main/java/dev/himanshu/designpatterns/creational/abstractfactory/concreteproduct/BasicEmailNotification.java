package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;

public class BasicEmailNotification implements EmailNotification {
    @Override
    public void sendEmail() {
        System.out.println("Sending Basic Email Notification");
    }
}
