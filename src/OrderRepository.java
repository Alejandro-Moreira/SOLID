/**
 * Persistence abstraction for storing and retrieving orders by ID.
 */
public interface OrderRepository {
    /**
     * Stores or updates the given order.
     */
    void save(Order order);

    /**
     * Finds an order by its identifier, or returns null if absent.
     */
    Order find(String id);
}
