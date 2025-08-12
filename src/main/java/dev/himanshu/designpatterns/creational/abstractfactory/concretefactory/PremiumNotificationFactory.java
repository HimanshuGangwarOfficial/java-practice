package dev.himanshu.designpatterns.creational.abstractfactory.concretefactory;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractfactory.NotificationFactory;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.PremiumEmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.PremiumPushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.concreteproduct.PremiumSMSNotification;

public class PremiumNotificationFactory implements NotificationFactory {
    @Override
    public EmailNotification createEmailNotification() {
        return new PremiumEmailNotification();
    }

    @Override
    public SMSNotification createSMSNotification() {
        return new PremiumSMSNotification();
    }

    @Override
    public PushNotification createPushNotification() {
        return new PremiumPushNotification();
    }
}
