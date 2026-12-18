/**
 * NotificationService
 * */
interface NotificationService{
    void sendNotification(String message);
}


class EmailNotification implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.println("Email notification send..."+message);
    }
}

class SMSNotification implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.println("SMS Notification sent..."+message);
    }
}

class PushNotification implements NotificationService{
    @Override
    public void sendNotification(String message){
        System.out.print("Push Notification send..."+message);
    }
}

class NotificationManager{
    NotificationService service;

    NotificationManager(NotificationService service){
        this.service = service;
    }

    void sendNotification(String message){
        service.sendNotification(message);
    }
}

public class NotificationSystem {
    
    public static void main(String args[]){
        System.out.println("Notification System Online...");

        NotificationService email = new EmailNotification();
        NotificationService sms = new SMSNotification();
        NotificationService push = new PushNotification();

        NotificationManager emailNotification = new NotificationManager(email);
        NotificationManager smsNotiication = new NotificationManager(sms);
        NotificationManager pushNotification = new NotificationManager(push);

        String message = "Hello";

        emailNotification.sendNotification(message);
        smsNotiication.sendNotification(message);
        pushNotification.sendNotification(message);
    }
}
