package latihan2_ocp.bad;



// Class ini MELANGGAR OCP karena setiap channel baru harus modify code ini
public class NotificationService {

    public void sendNotification(String message, String type, String recipient) {

        // Masalah: If-else chain yang terus bertambah setiap ada channel baru
        if (type.equals("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + message);
        }

        else if (type.equals("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + message);
        }

        // Contoh pelanggaran OCP — jika mau tambah channel BARU, HARUS edit class ini!
        else if (type.equals("WHATSAPP")) {
            System.out.println("Sending WhatsApp message to: " + recipient);
            System.out.println("Content: " + message);
        }

        else if (type.equals("TELEGRAM")) {
            System.out.println("Sending Telegram message to: " + recipient);
            System.out.println("Content: " + message);
        }

        else {
            System.out.println("ERROR: Unknown notification type: " + type);
        }
    }
}
