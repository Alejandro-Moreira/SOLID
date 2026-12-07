import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Calculates the final order amount by delegating to extensible discount policies.
 */
public class DiscountCalculator {
    private final List<DiscountPolicy> policies;
    private final DiscountPolicy defaultPolicy;

    /**
     * Creates a calculator with the built-in discount policies.
     */
    public DiscountCalculator() {
        this(Arrays.asList(
                new RegularDiscountPolicy(),
                new PremiumDiscountPolicy(),
                new VipDiscountPolicy()
        ));
    }

    /**
     * Creates a calculator with a custom ordered list of discount policies.
     */
    public DiscountCalculator(List<DiscountPolicy> policies) {
        if (policies == null) {
            throw new IllegalArgumentException("Policies list cannot be null");
        }
        this.policies = Collections.unmodifiableList(new ArrayList<>(policies));
        this.defaultPolicy = new NoDiscountPolicy();
    }

    /**
     * Returns the final amount in cents for the given order.
     */
    public long finalAmount(Order order) {
        for (DiscountPolicy policy : policies) {
            if (policy.supports(order.getCustomerType())) {
                return policy.apply(order.getTotalCents());
            }
        }
        return defaultPolicy.apply(order.getTotalCents());
    }
}
