package dev.himanshu.designpatterns.creational.abstractfactory.concretefactory;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractfactory.NotificationFactory;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.BasicEmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.BasicPushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.BasicSMSNotification;

public class BasicNotificationFactory implements NotificationFactory {
    @Override
    public EmailNotification createEmailNotification() {
        return new BasicEmailNotification();
    }

    @Override
    public SMSNotification createSMSNotification() {
        return new BasicSMSNotification();
    }

    @Override
    public PushNotification createPushNotification() {
        return new BasicPushNotification();
    }
}
