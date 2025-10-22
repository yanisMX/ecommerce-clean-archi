package clean_archi_test.example.module.order.createOrder;

import clean_archi_test.example.module.order.Order;
import clean_archi_test.example.module.order.OrderItemDto;
import clean_archi_test.example.module.order.OrderRepository;
import clean_archi_test.example.module.order.Status;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class CreateOrderUseCase {

    private OrderRepository orderRepository;

    public Order execute(OrderItemDto orderItem) throws Exception {
        Order order = orderRepository.findFirstByStatus(Status.CART).orElseGet(() -> {
            Order o = new Order();
            o.setCreatedAt(LocalDateTime.now());
            o.setStatus(Status.CART);
            return o;
        });

        order.addOrderItemsToOrder(orderItem);

        orderRepository.save(order);
        return order;
    }

}
