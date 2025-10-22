package clean_archi_test.example.module.order;

import clean_archi_test.example.module.product.Product;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    private int totalPrice;

    private LocalDateTime payedAt;

    private LocalDateTime canceledAt;

    private LocalDateTime shippedAt;

    public void addOrderItemsToOrder(OrderItemDto orderItemDto) throws Exception {
        if(!checkQuantity(orderItemDto.quantity())){
            throw new Exception("Cette commande a une quantité de produit non convenable : doit être supérieur à 0 et max 2");
        }

        this.createOrIncrementOrderItem(orderItemDto);
        recalculateTotalPrice();
    }

    public boolean isEmpty() {
        return orderItems.isEmpty();
    }

    private void recalculateTotalPrice() {
        totalPrice = orderItems.stream()
                .mapToInt(item -> item.getUnitPrice() * item.getQuantity())
                .sum();
    }

    private boolean checkQuantity(int productQuantity){
        return productQuantity > 0 && productQuantity < 3;
    }

    private void createOrIncrementOrderItem(OrderItemDto orderItemDto) throws Exception {
        Product product = orderItemDto.product();

        OrderItem existingItem = orderItems.stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem == null) {
            if (orderItems.size() >= 5) {
                throw new Exception("Une commande ne peut pas contenir plus de 5 produits différents");
            }
            if (product.getStock() < orderItemDto.quantity()) {
                throw new Exception("Pas de stock pour ce produit");
            }
            OrderItem newOrderItem = new OrderItem();
            newOrderItem.setOrder(this);
            newOrderItem.setProduct(orderItemDto.product());
            newOrderItem.setQuantity(orderItemDto.quantity());
            newOrderItem.setUnitPrice(orderItemDto.unitPrice());
            orderItems.add(newOrderItem);
        } else {
            int newQuantity = existingItem.getQuantity() + orderItemDto.quantity();
            if (newQuantity > 2) {
                throw new Exception("Vous ne pouvez pas avoir plus de 2 fois le même produit");
            }
            if (product.getStock() < newQuantity) {
                throw new Exception("Pas de stock pour ce produit");
            }
            existingItem.setQuantity(newQuantity);
        }

    }
}
