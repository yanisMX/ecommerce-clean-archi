package clean_archi_test.example.module.order.orderException;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long id) {
        super("Order with id : " + id + " not found");
    }
}
