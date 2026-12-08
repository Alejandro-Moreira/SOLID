import java.util.Arrays;

public class OrderManagementTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        Order regular = new Order("T1", 10000, "REGULAR");
        Order premium = new Order("T2", 20000, "PREMIUM");
        check("Regular discount", calculator.finalAmount(regular) == 9500);
        check("Premium discount", calculator.finalAmount(premium) == 18000);
        check("No discount", calculator.finalAmount(new Order("T3", 10000, "OTHER")) == 10000);
        OrderService service = new OrderService(
                new MemoryOrderRepository(),
                calculator,
                new InvoiceGenerator(),
                new OrderNotifier(new EmailNotification())
        );
        check("Immediate payment", service.processOrder(regular, new CreditCardPayment()) == 9500);
        check("Deferred payment", service.processOrder(premium, new DeferredPayment()) == 0);
        check("Stored regular order", service.findOrder("T1") == regular);
        check("Stored deferred order", service.findOrder("T2") == premium);
        check("Unknown order", service.findOrder("missing") == null);

        // Additional SOLID verification scenarios
        Order vip = new Order("T4", 10000, "VIP");
        check("VIP discount", calculator.finalAmount(vip) == 8000);
        check("VIP immediate payment", service.processOrder(vip, new CreditCardPayment()) == 8000);

        DiscountCalculator customCalculator = new DiscountCalculator(Arrays.asList(
                new PercentageDiscountPolicy("EMPLOYEE", 30)
        ));
        check("Custom OCP discount policy", customCalculator.finalAmount(new Order("T5", 10000, "EMPLOYEE")) == 7000);

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        check("SRP invoice generation", invoiceGenerator.generate(vip, 8000, 8000)
                .equals("INVOICE T4 | total cents=8000 | collected cents=8000"));

        boolean rejectedNonPositive = false;
        try {
            new CreditCardPayment().pay(0);
        } catch (IllegalArgumentException ex) {
            rejectedNonPositive = true;
        }
        check("LSP payment positive precondition", rejectedNonPositive);

        final String[] capturedEmail = new String[1];
        EmailSender spyEmail = message -> capturedEmail[0] = message;
        new OrderNotifier(spyEmail).notifyOrderConfirmed(vip);
        check("ISP email sender confirmation", "Order confirmed: T4".equals(capturedEmail[0]));

        OrderRepository alternativeRepository = new ListOrderRepository();
        OrderService alternativeService = new OrderService(
                alternativeRepository,
                calculator,
                new InvoiceGenerator(),
                new OrderNotifier(message -> {})
        );
        Order alternativeOrder = new Order("T6", 10000, "REGULAR");
        long alternativeCollected = alternativeService.processOrder(
                alternativeOrder, new CreditCardPayment());
        check("DIP alternative repository substitution",
                alternativeCollected == 9500
                        && alternativeService.findOrder("T6") == alternativeOrder);

        System.out.println("Passed: " + passed);
    }
}
