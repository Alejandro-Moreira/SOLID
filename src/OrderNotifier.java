/**
 * Formats and sends order confirmation messages through a notification service.
 */
public class OrderNotifier {
    private final NotificationService notificationService;

    /**
     * Creates an order notifier backed by the provided notification service.
     */
    public OrderNotifier(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Sends an order confirmation notification for the given order.
     */
    public void notifyOrderConfirmed(Order order) {
        notificationService.sendEmail("Order confirmed: " + order.getId());
    }
}
