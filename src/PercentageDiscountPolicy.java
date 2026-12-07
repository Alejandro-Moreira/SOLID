/**
 * Reusable percentage-based discount policy for a specific customer type.
 */
public class PercentageDiscountPolicy implements DiscountPolicy {
    private final String customerType;
    private final int percentage;

    /**
     * Creates a percentage discount policy for the specified customer type.
     */
    public PercentageDiscountPolicy(String customerType, int percentage) {
        if (customerType == null || percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid discount policy parameters");
        }
        this.customerType = customerType;
        this.percentage = percentage;
    }

    @Override
    public boolean supports(String customerType) {
        return this.customerType.equals(customerType);
    }

    @Override
    public long apply(long totalCents) {
        return totalCents - totalCents * percentage / 100;
    }
}
