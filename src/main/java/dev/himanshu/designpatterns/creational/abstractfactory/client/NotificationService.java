package dev.himanshu.designpatterns.creational.abstractfactory.client;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractfactory.NotificationFactory;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;

public class NotificationService {
    private final EmailNotification emailNotification;
    private final SMSNotification smsNotification;
    private final PushNotification pushNotification;

    public NotificationService(NotificationFactory factory) {
        this.emailNotification = factory.createEmailNotification();
        this.smsNotification = factory.createSMSNotification();
        this.pushNotification = factory.createPushNotification();
    }

    public void notifyAllChannels() {
        emailNotification.sendEmail();
        smsNotification.sendSMS();
        pushNotification.sendPush();
    }
}
