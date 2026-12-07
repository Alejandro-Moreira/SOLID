/**
 * Immediate payment modality that collects the full order amount at checkout.
 */
public class CreditCardPayment extends Payment {
    @Override
    protected long executePayment(long amountCents) {
        return amountCents;
    }
}
