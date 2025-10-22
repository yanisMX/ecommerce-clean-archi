package clean_archi_test.example.module.order;

import clean_archi_test.example.module.product.Product;

public record OrderItemDto(Product product, int unitPrice, int quantity) {
}

