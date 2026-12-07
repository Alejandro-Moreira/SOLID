/**
 * Fallback discount policy that applies no discount (0%).
 */
public class NoDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean supports(String customerType) {
        return true;
    }

    @Override
    public long apply(long totalCents) {
        return totalCents;
    }
}
