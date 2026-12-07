/**
 * Segregated notification contract for sending SMS messages.
 */
public interface SmsSender {
    void sendSMS(String message);
}
