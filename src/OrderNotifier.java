/**
 * Formats and sends order confirmation messages through an email sender.
 */
public class OrderNotifier {
    private final EmailSender emailSender;

    /**
     * Creates an order notifier backed by the provided email sender.
     */
    public OrderNotifier(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    /**
     * Sends an order confirmation notification for the given order.
     */
    public void notifyOrderConfirmed(Order order) {
        emailSender.sendEmail("Order confirmed: " + order.getId());
    }
}
