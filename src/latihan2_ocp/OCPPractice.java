package latihan2_ocp;


import latihan2_ocp.bad.NotificationService;
import latihan2_ocp.good.*;

import java.util.Arrays;

public class OCPPractice {
    public static void main(String[] args) {

        System.out.println("=== DEMO OCP (BAD VERSION) ===");
        NotificationService badService = new NotificationService();
        badService.sendNotification("Hello BAD OCP!", "EMAIL", "adrian@example.com");
        badService.sendNotification("Hello BAD OCP!", "SMS", "089123456");

        // Jika kamu tambahkan WhatsApp di bad version → harus modify class → melanggar OCP

        System.out.println("\n=== DEMO OCP (GOOD VERSION) ===");

        // Buat list sender (bisa ditambah tanpa modify NotificationService!)
        java.util.List<NotificationSender> senders = Arrays.asList(
                new EmailSender(),
                new SmsSender(),
                new WhatsAppSender() // CHANNEL BARU TANPA MODIFY!
        );

        latihan2_ocp.good.NotificationService goodService =
                new latihan2_ocp.good.NotificationService(senders);

        goodService.sendNotification("Hello GOOD OCP!", "adrian@example.com");
    }
}
