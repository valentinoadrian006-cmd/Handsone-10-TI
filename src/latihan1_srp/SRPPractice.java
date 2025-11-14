package latihan1_srp;


import latihan1_srp.bad.NotificationService;
// import latihan1_srp.good.*; // Uncomment setelah refactoring selesai

public class SRPPractice {
    public static void main(String[] args) {

        System.out.println("=== BAD PRACTICE: Melanggar SRP ===\n");

        NotificationService badService = new NotificationService();
        badService.sendNotification("Hello World", "EMAIL", "user@example.com");

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("NotificationService memiliki TERLALU BANYAK tanggung jawab:");
        System.out.println("1. Validasi message");
        System.out.println("2. Format message");
        System.out.println("3. Kirim via EMAIL");
        System.out.println("4. Kirim via SMS");
        System.out.println("5. Logging");
        System.out.println("6. Simpan ke database");
        System.out.println("\nSatu class, BANYAK alasan untuk berubah = MELANGGAR SRP!");

        System.out.println("\n" + "=".repeat(70));

        System.out.println("\n=== GOOD PRACTICE: Mengikuti SRP ===\n");

        // Nanti uncomment setelah folder good/ selesai
    }
}
