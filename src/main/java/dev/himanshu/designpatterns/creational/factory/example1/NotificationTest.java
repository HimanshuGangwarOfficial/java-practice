package dev.himanshu.designpatterns.creational.factory.example1;

public class NotificationTest {
    public static void main(String[] args) {
        Notification notification1 = NotificationFactory.createNotification("email");
        notification1.notifyUser();  // Output: Sending an Email Notification

        Notification notification2 = NotificationFactory.createNotification("sms");
        notification2.notifyUser();  // Output: Sending an SMS Notification

        Notification notification3 = NotificationFactory.createNotification("push");
        notification3.notifyUser();  // Output: Sending a Push Notification
    }
}
