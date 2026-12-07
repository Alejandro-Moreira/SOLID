/**
 * Deferred payment modality that records the obligation and collects 0 cents today.
 */
public class DeferredPayment extends Payment {
    @Override
    protected long executePayment(long amountCents) {
        return 0;
    }
}
