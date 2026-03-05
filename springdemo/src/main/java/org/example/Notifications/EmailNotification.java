package org.example.Notifications;

public class EmailNotification implements NotificationService{

    @Override
    public void send() {
        System.out.println("EmailNotification");
        System.out.println("Hello");
    }
}
