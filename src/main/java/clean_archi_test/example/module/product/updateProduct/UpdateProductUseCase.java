package clean_archi_test.example.module.product.updateProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductDto;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateProductUseCase {

    private final ProductRepository productRepository;

    public UpdateProductUseCase(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product execute(Long id, ProductDto productChange) throws Exception {
        Product productToFind = this.productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException(id));

        return productToFind.updateProduct(
                productChange.getTitle(),
                productChange.getDescription(),
                productChange.getPrice(),
                productChange.getStock());
    }

}
