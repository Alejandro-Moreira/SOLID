/**
 * Discount policy applying a 20% discount to VIP customers.
 */
public class VipDiscountPolicy extends PercentageDiscountPolicy {
    public VipDiscountPolicy() {
        super("VIP", 20);
    }
}
