package clean_archi_test.example.module.order.shipOrder;

import clean_archi_test.example.module.order.*;
import clean_archi_test.example.module.order.orderException.InvalidOrderOperationException;
import clean_archi_test.example.module.order.orderException.OrderNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ShipOrderUseCase {

    private final OrderRepository orderRepository;

    public Order execute(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.getStatus() != Status.PAID) {
            throw new InvalidOrderOperationException("La commande doit être en status paid pour être livrée");
        }

        order.setStatus(Status.SHIPPED);
        order.setShippedAt(LocalDateTime.now());
        orderRepository.save(order);
        return order;
    }
}
