package latihan3_lsp.bad;



// Implementation yang MELANGGAR LSP
// Class ini TIDAK bisa menggantikan parent (NotificationSender)
// karena perilakunya tidak sesuai kontrak (send() harusnya bisa berjalan)
public class ReadOnlySender extends NotificationSender {

    public ReadOnlySender() {
        super("READONLY");
    }

    @Override
    public boolean send(String recipient, String message) {
        // ❌ MASALAH 1: Melempar exception
        // Parent class tidak menyatakan bahwa send() bisa throw exception.
        // Ini membuat subclass tidak substitutable → MELANGGAR LSP.
        throw new UnsupportedOperationException("This sender is read-only!");

        // ❌ MASALAH 2:
        // Client code yang menggunakan NotificationSender EXPECT send() dapat dipanggil.
        // Tapi ReadOnlySender membuat program crash → pelanggaran kontrak parent.
    }
}
