package clean_archi_test.example.module.product.readProduct;

import clean_archi_test.example.module.product.Product;

import java.util.List;

public interface ReadProductInterface {

    Product executeForReadOneProduct(Long id);

    List<Product> executeForReadAllProducts();
}
