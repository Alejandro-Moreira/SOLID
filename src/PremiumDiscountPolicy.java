/**
 * Discount policy applying a 10% discount to PREMIUM customers.
 */
public class PremiumDiscountPolicy extends PercentageDiscountPolicy {
    public PremiumDiscountPolicy() {
        super("PREMIUM", 10);
    }
}
