package clean_archi_test.example.module.order.cancelOrder;

import clean_archi_test.example.module.order.*;
import clean_archi_test.example.module.order.orderException.InvalidOrderOperationException;
import clean_archi_test.example.module.order.orderException.OrderNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class CancelOrderUseCase {

    private final OrderRepository orderRepository;

    public Order execute(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.getStatus() != Status.CART) {
            throw new InvalidOrderOperationException("La commande doit être en status cart pour être annulée");
        }

        order.setStatus(Status.CANCELED);
        order.setCanceledAt(LocalDateTime.now());
        orderRepository.save(order);
        return order;
    }


}
