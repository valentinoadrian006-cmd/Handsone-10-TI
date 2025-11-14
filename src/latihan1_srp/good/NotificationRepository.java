package latihan1_srp.good;


public class NotificationRepository {

    public void save(String type, String recipient, String message) {
        System.out.println("[Repository] DB: Saving notification record...");
        System.out.println("[Repository] => Type: " + type);
        System.out.println("[Repository] => Recipient: " + recipient);
        System.out.println("[Repository] => Message: " + message);
    }
}
