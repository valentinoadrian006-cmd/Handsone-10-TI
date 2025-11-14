package latihan3_lsp.bad;


// Implementation yang BENAR - mengikuti kontrak parent (walaupun parentnya bermasalah)
public class EmailSender extends NotificationSender {

    public EmailSender() {
        super("EMAIL");
    }

    @Override
    public boolean send(String recipient, String message) {
        // Implementasi normal, mampu mengirim notifikasi
        System.out.println("✓ Notification sent via EMAIL to " + recipient);
        return true;
    }
}
