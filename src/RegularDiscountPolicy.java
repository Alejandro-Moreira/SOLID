/**
 * Discount policy applying a 5% discount to REGULAR customers.
 */
public class RegularDiscountPolicy extends PercentageDiscountPolicy {
    public RegularDiscountPolicy() {
        super("REGULAR", 5);
    }
}
