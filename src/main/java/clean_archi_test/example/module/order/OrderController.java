package clean_archi_test.example.module.order;

import clean_archi_test.example.module.order.cancelOrder.CancelOrderUseCase;
import clean_archi_test.example.module.order.createOrder.CreateOrderUseCase;
import clean_archi_test.example.module.order.payOrder.PayOrderUseCase;
import clean_archi_test.example.module.order.shipOrder.ShipOrderUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@AllArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final PayOrderUseCase payOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final ShipOrderUseCase shipOrderUseCase;

    @PostMapping("/")
    public ResponseEntity<Order> createOrder(@RequestBody OrderItemDto orderItemDto) throws Exception {
        Order order = this.createOrderUseCase.execute(orderItemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PostMapping("/items")
    public ResponseEntity<Order> addItem(@RequestBody OrderItemDto orderItemDto) throws Exception {
        Order order = this.createOrderUseCase.execute(orderItemDto);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Order> pay(@PathVariable Long id) {
        Order order = this.payOrderUseCase.execute(id);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Order> cancel(@PathVariable Long id) {
        Order order = this.cancelOrderUseCase.execute(id);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{id}/ship")
    public ResponseEntity<Order> ship(@PathVariable Long id) {
        Order order = this.shipOrderUseCase.execute(id);
        return ResponseEntity.ok(order);
    }
}
