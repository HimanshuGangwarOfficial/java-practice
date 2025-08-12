package dev.himanshu.designpatterns.creational.abstractfactory.abstractfactory;

import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.EmailNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.PushNotification;
import dev.himanshu.designpatterns.creational.abstractfactory.abstractproduct.SMSNotification;

public interface NotificationFactory {
    EmailNotification createEmailNotification();
    SMSNotification createSMSNotification();
    PushNotification createPushNotification();
}
