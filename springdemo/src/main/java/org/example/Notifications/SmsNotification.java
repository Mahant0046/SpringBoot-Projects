package org.example.Notifications;

public class SmsNotification implements NotificationService{

    @Override
    public void send() {
        System.out.println("Sms Notification");
        System.out.println("Hi");
    }
}
