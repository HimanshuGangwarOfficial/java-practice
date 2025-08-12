package dev.himanshu.designpatterns.creational.abstractfactory.client;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractfactory.NotificationFactory;
import dev.himanshu.designpatterns.creational.abstractfactory.concretefactory.BasicNotificationFactory;
import dev.himanshu.designpatterns.creational.abstractfactory.concretefactory.PremiumNotificationFactory;

public class NotificationServiceTest {

    public static void main(String[] args) {

        NotificationFactory notificationFactory = new PremiumNotificationFactory();

        NotificationService notificationService = new NotificationService(notificationFactory);
        notificationService.notifyAllChannels();
    }
}
