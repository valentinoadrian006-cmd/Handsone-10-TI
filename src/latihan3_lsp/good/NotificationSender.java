package latihan3_lsp.good;


// Parent class dengan CLEAR CONTRACT
// Semua subclass HARUS mengikuti kontrak ini
public abstract class NotificationSender {
    protected String senderName;

    public NotificationSender(String senderName) {
        this.senderName = senderName;
    }


    public abstract boolean send(String recipient, String message);

    public String getType() {
        return senderName;
    }
}
