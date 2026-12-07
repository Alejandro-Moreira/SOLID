/**
 * Formats and prints invoices for processed orders.
 */
public class InvoiceGenerator {
    /**
     * Builds the invoice line for an order and its payment amounts in cents.
     */
    public String generate(Order order, long amountCents, long collectedCents) {
        return "INVOICE " + order.getId()
                + " | total cents=" + amountCents
                + " | collected cents=" + collectedCents;
    }

    /**
     * Outputs the formatted invoice to standard output.
     */
    public void printInvoice(Order order, long amountCents, long collectedCents) {
        System.out.println(generate(order, amountCents, collectedCents));
    }
}
