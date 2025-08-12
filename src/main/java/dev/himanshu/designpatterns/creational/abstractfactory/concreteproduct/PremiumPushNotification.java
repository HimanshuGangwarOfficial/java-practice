package dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;

public class PremiumPushNotification implements PushNotification {
    @Override
    public void sendPush() {
        System.out.println("Sending Premium Push Notification with analytics");
    }
}
