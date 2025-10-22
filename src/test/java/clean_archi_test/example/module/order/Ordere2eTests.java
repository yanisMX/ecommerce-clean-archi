package clean_archi_test.example.module.order;

import clean_archi_test.example.module.order.cancelOrder.CancelOrderUseCase;
import clean_archi_test.example.module.order.createOrder.CreateOrderUseCase;
import clean_archi_test.example.module.order.orderException.InvalidOrderOperationException;
import clean_archi_test.example.module.order.payOrder.PayOrderUseCase;
import clean_archi_test.example.module.order.shipOrder.ShipOrderUseCase;
import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class Ordere2eTests {

    @Autowired
    private CreateOrderUseCase createOrderUseCase;

    @Autowired
    private PayOrderUseCase payOrderUseCase;

    @Autowired
    private CancelOrderUseCase cancelOrderUseCase;

    @Autowired
    private ShipOrderUseCase shipOrderUseCase;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @BeforeEach
    void cleanDb() {
        orderRepository.deleteAll();
        productRepository.deleteAll();
    }

    private Product newProduct(String title, String desc, int price, long stock) throws Exception {
        Product p = new Product(title, desc, price, stock);
        return productRepository.save(p);
    }

    @Test
    void shouldAddAndIncrementItemsAndComputeTotal() throws Exception {
        // GIVEN
        Product lampe = newProduct("Lampe", "Lampe de chevet", 100, 5);

        // WHEN
        Order o1 = createOrderUseCase.execute(new OrderItemDto(lampe, lampe.getPrice(), 1));

        // THEN
        assertThat(o1.getStatus()).isEqualTo(Status.CART);
        assertThat(o1.getOrderItems()).hasSize(1);
        assertThat(o1.getOrderItems().getFirst().getQuantity()).isEqualTo(1);
        assertThat(o1.getTotalPrice()).isEqualTo(100);

        // WHEN: add same product again
        Order o2 = createOrderUseCase.execute(new OrderItemDto(lampe, lampe.getPrice(), 1));

        // THEN: incremented to 2, total doubled
        assertThat(o2.getOrderItems()).hasSize(1);
        assertThat(o2.getOrderItems().getFirst().getQuantity()).isEqualTo(2);
        assertThat(o2.getTotalPrice()).isEqualTo(200);
    }

    @Test
    void shouldNotAllowMoreThanTwoSameProduct() throws Exception {
        // GIVEN
        Product p = newProduct("Lampe", "Lampe de chevet", 100, 10);
        createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 1));
        createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 1));

        // WHEN THEN
        assertThatThrownBy(() -> createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 1)))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Vous ne pouvez pas avoir plus de 2 fois le même produit");
    }

    @Test
    void shouldFailWhenStockInsufficientOnAdd() throws Exception {
        // GIVEN
        Product p = newProduct("Lampe", "Lampe de chevet", 100, 1);

        // WHEN THEN
        assertThatThrownBy(() -> createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 2)))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Pas de stock pour ce produit");
    }

    @Test
    void shouldPayOrder_DecrementStock_AndSetPaid() throws Exception {
        // GIVEN
        Product p = newProduct("Table", "Table basse", 200, 5);
        Order cart = createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 2));
        Long orderId = cart.getId();

        // WHEN
        Order paid = payOrderUseCase.execute(orderId);

        // THEN
        assertThat(paid.getStatus()).isEqualTo(Status.PAID);
        assertThat(paid.getPayedAt()).isNotNull();
        // stock decremented
        Product reloaded = productRepository.findById(p.getId()).orElseThrow();
        assertThat(reloaded.getStock()).isEqualTo(3);
    }

    @Test
    void shouldCancelOrder_FromCart() throws Exception {
        // GIVEN
        Product p = newProduct("Chaise", "Chaise", 50, 3);
        Order cart = createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 1));
        Long orderId = cart.getId();

        // WHEN
        Order canceled = cancelOrderUseCase.execute(orderId);

        // THEN
        assertThat(canceled.getStatus()).isEqualTo(Status.CANCELED);
        assertThat(canceled.getCanceledAt()).isNotNull();
    }

    @Test
    void shouldShipOnlyWhenPaid() throws Exception {
        // GIVEN: create cart with item
        Product p = newProduct("Canapé", "Canapé 2 places", 500, 2);
        Order o = createOrderUseCase.execute(new OrderItemDto(p, p.getPrice(), 1));
        Long orderId = o.getId();
        assertThat(orderId).isNotNull();

        // WHEN THEN: cannot ship while CART
        assertThatThrownBy(() -> shipOrderUseCase.execute(orderId))
                .isInstanceOf(InvalidOrderOperationException.class)
                .hasMessageContaining("status paid");

        // WHEN: pay then ship
        Order paid = payOrderUseCase.execute(orderId);
        assertThat(paid.getStatus()).isEqualTo(Status.PAID);

        Order shipped = shipOrderUseCase.execute(orderId);
        assertThat(shipped.getStatus()).isEqualTo(Status.SHIPPED);
        assertThat(shipped.getShippedAt()).isNotNull();
    }
}
