/**
 * Segregated notification contract for sending push messages.
 */
public interface PushSender {
    void sendPush(String message);
}
