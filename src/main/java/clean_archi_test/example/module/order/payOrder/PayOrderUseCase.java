package clean_archi_test.example.module.order.payOrder;

import clean_archi_test.example.module.order.*;
import clean_archi_test.example.module.order.orderException.InvalidOrderOperationException;
import clean_archi_test.example.module.order.orderException.OrderNotFoundException;
import clean_archi_test.example.module.order.orderException.StockUnavailableException;
import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class PayOrderUseCase {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public Order execute(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.getStatus() != Status.CART) {
            throw new InvalidOrderOperationException("La commande doit être en status cart pour être payée");
        }

        if (order.isEmpty()) {
            throw new InvalidOrderOperationException("La commande doit contenir au moins 1 produit");
        }

        for (OrderItem item : order.getOrderItems()) {
            updateStock(item);
        }

        Order orderPaid = this.markOrderAsPaid(order);
        orderRepository.save(orderPaid);
        return orderPaid;
    }

    private Order markOrderAsPaid(Order order){
        order.setStatus(Status.PAID);
        order.setPayedAt(LocalDateTime.now());
        return order;
    }

    private void updateStock(OrderItem item) {
        Product product = item.getProduct();
        long remaining = product.getStock() - item.getQuantity();
        if (remaining < 0) {
            throw new StockUnavailableException("Stock insuffisant pour le produit " + product.getTitle());
        }
        product.setStock(remaining);
        productRepository.save(product);
    }
}
