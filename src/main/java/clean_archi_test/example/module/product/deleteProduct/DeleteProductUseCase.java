package clean_archi_test.example.module.product.deleteProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteProductUseCase {

    private ProductRepository productRepository;

    public void setRepository(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public void execute(Long id){

        Product findProduct = this.productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));

        this.productRepository.delete(findProduct);
    }
}
