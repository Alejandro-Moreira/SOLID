import java.util.Objects;

/**
 * Coordinates the order processing workflow using injected abstractions.
 */
public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoiceGenerator;
    private final OrderNotifier notifier;

    /**
     * Creates an OrderService with all required collaborators injected.
     */
    public OrderService(
            OrderRepository repository,
            DiscountCalculator discounts,
            InvoiceGenerator invoiceGenerator,
            OrderNotifier notifier) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
        this.discounts = Objects.requireNonNull(discounts, "discounts must not be null");
        this.invoiceGenerator = Objects.requireNonNull(invoiceGenerator, "invoiceGenerator must not be null");
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        invoiceGenerator.printInvoice(order, amount, collected);
        notifier.notifyOrderConfirmed(order);
        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}
