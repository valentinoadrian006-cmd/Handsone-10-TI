package latihan1_srp.good;



public class NotificationService {

    private final MessageValidator validator;
    private final MessageFormatter formatter;
    private final EmailSender emailSender;
    private final SmsSender smsSender;
    private final NotificationLogger logger;
    private final NotificationRepository repository;

    public NotificationService(
            MessageValidator validator,
            MessageFormatter formatter,
            EmailSender emailSender,
            SmsSender smsSender,
            NotificationLogger logger,
            NotificationRepository repository) {

        this.validator = validator;
        this.formatter = formatter;
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.logger = logger;
        this.repository = repository;
    }

    public void sendNotification(String message, String type, String recipient) {

        validator.validate(message);
        String formatted = formatter.format(message);

        if (type.equalsIgnoreCase("EMAIL")) {
            emailSender.send(recipient, formatted);
        } else if (type.equalsIgnoreCase("SMS")) {
            smsSender.send(recipient, formatted);
        } else {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }

        logger.log(type, recipient);
        repository.save(type, recipient, formatted);
    }
}
