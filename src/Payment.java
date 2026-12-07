/**
 * Represents a payment modality capable of processing an order amount in cents.
 */
public abstract class Payment {
    /**
     * Processes a payment for a positive order amount in cents and returns
     * the amount collected immediately (between 0 and amountCents, inclusive).
     */
    public final long pay(long amountCents) {
        if (amountCents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        long collected = executePayment(amountCents);
        if (collected < 0 || collected > amountCents) {
            throw new IllegalStateException("Collected amount out of contract bounds");
        }
        return collected;
    }

    /**
     * Executes the modality-specific collection rule for a positive amount.
     */
    protected abstract long executePayment(long amountCents);
}
