package clean_archi_test.example.module.product.readProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ReadProductUseCase implements ReadProductInterface {

    private final ProductRepository productRepository;

    public Product executeForReadOneProduct(Long id) {

        Product product = this.productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        return product;


    }

    public List<Product> executeForReadAllProducts(){

        return (List<Product>) this.productRepository.findAll();
    }

}
