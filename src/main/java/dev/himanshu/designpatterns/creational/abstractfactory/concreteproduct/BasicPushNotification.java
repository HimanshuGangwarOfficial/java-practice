package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;

public class BasicPushNotification implements PushNotification {
    @Override
    public void sendPush() {
        System.out.println("Sending Basic Push Notification");
    }
}
