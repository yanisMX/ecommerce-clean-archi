package clean_archi_test.example.module.product;


import clean_archi_test.example.module.product.createProduct.CreateProductUseCase;
import clean_archi_test.example.module.product.deleteProduct.DeleteProductUseCase;
import clean_archi_test.example.module.product.readProduct.ReadProductInterface;
import clean_archi_test.example.module.product.updateProduct.UpdateProductUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;

    private final ReadProductInterface readProductUseCase;

    private final UpdateProductUseCase updateProductUseCase;

    private final DeleteProductUseCase deleteProductUseCase;

    public ProductController(CreateProductUseCase createProductUseCase,
                             ReadProductInterface readProductUseCase,
                             UpdateProductUseCase updateProductUseCase,
                             DeleteProductUseCase deleteProductUseCase1) {
        this.createProductUseCase = createProductUseCase;
        this.updateProductUseCase = updateProductUseCase;
        this.readProductUseCase = readProductUseCase;
        this.deleteProductUseCase = deleteProductUseCase1;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) throws Exception {
        Product product = this.readProductUseCase.executeForReadOneProduct(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/")
    public ResponseEntity<List<Product>> findAll() {
        List<Product> products = this.readProductUseCase.executeForReadAllProducts();
        return ResponseEntity.ok(products);
    }

    @PostMapping("/")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDto createProductDto) throws Exception {
        Product product = this.createProductUseCase.execute(createProductDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) throws Exception {
        Product product = this.updateProductUseCase.execute(id, productDto);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        this.deleteProductUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
