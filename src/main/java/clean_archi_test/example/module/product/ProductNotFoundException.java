package clean_archi_test.example.module.product;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Product with id : " + id + " not found");
    }
}
