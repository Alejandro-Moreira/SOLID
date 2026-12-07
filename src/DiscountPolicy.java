/**
 * Strategy interface representing an extensible discount rule for orders.
 */
public interface DiscountPolicy {
    /**
     * Returns true if this policy applies to the given customer type.
     */
    boolean supports(String customerType);

    /**
     * Calculates the final amount in cents after applying the discount.
     */
    long apply(long totalCents);
}
