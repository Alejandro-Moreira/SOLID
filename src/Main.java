/**
 * Composition root demonstrating the refactored SOLID Order Management System.
 */
public class Main {
    public static void main(String[] args) {
        OrderRepository repository = new MemoryOrderRepository();
        DiscountCalculator discounts = new DiscountCalculator();
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        OrderNotifier notifier = new OrderNotifier(new EmailNotification());
        OrderService service = new OrderService(repository, discounts, invoiceGenerator, notifier);

        service.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment());
        service.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment());
    }
}
