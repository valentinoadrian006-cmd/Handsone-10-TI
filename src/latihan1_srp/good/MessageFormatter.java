package latihan1_srp.good;


public class MessageFormatter {

    public String format(String message) {
        long timestamp = System.currentTimeMillis();
        String formatted = message.toUpperCase() + " [SENT AT: " + timestamp + "]";
        System.out.println("[Formatter] Message formatted: " + formatted);
        return formatted;
    }
}
