package clean_archi_test.example.module.product.createProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductDto;
import clean_archi_test.example.module.product.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateProductUseCase {


    private final ProductRepository productRepository;

    public CreateProductUseCase(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product execute(ProductDto dto) throws Exception {
        Product productToCreate = new Product(dto.getTitle(), dto.getDescription(), dto.getPrice(), dto.getStock());
        productRepository.save(productToCreate);
        return productToCreate;
    }

}
