package latihan3_lsp.good;



// Implementation yang FOLLOWS contract
public class EmailSender extends NotificationSender {

    public EmailSender() {
        super("EMAIL");
    }

    @Override
    public boolean send(String recipient, String message) {
        // VALIDASI SESUAI KONTRAK
        if (recipient == null || message == null) {
            return false; // TIDAK BOLEH THROW EXCEPTION
        }

        // SIMULATE EMAIL SEND
        System.out.println("[EmailSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
