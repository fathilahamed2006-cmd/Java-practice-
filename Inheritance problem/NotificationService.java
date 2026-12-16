class Notification {
    String recipient;
    String message;
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }
    void send() {
        System.out.println("Message: " + message);
    }
}
class EmailNotification extends Notification {
    String subject;
    boolean attachment;
    EmailNotification(String recipient, String message,String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }
    EmailNotification(Notification n, String subject,boolean attachment) {
        super(n);
        this.subject = subject;
        this.attachment = attachment;
    }
    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;
    SMSNotification(Notification n, String phoneNumber,int characterLimit) {
        super(n);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }
    void send() {
        System.out.println("\nSMS NOTIFICATION");
        System.out.println("Phone: " + phoneNumber);
        String sms = message;
        if (sms.length() > characterLimit) {
            sms = sms.substring(0, characterLimit);
        }
        System.out.println("Message: " + sms);
    }
}
class PushNotification extends Notification {
    String deviceId;
    String priority;
    PushNotification(Notification n, String deviceId,String priority) {
        super(n);
        this.deviceId = deviceId;
        this.priority = priority;
    }
    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}
public class NotificationService {
    public static void main(String[] args) {
        Notification n = new Notification(
            "Arun",
            "Your order has been successfully delivered"
        );
        EmailNotification email = new EmailNotification(n, "Order Update", true);
        SMSNotification sms = new SMSNotification(n, "9876543210", 20);
        PushNotification push = new PushNotification(n, "DEVICE101", "High");
        email.send();
        sms.send();
        push.send();
    }
}
