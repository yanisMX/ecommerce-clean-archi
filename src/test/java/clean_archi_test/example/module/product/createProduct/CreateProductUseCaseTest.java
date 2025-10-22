package clean_archi_test.example.module.product.createProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductDto;
import clean_archi_test.example.module.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CreateProductUseCaseTest {

    @InjectMocks
    CreateProductUseCase createProductUseCase;

    @Mock
    ProductRepository mockRepository;

    @Test
    void shouldCreateProductSuccessfully() throws Exception {
        //GIVEN
        ProductDto productToCreate = new ProductDto();
        productToCreate.setTitle("Lampe");
        productToCreate.setDescription("Lampe de chevet");
        productToCreate.setPrice(500);
        productToCreate.setStock(20L);

        //WHEN
        Product result = createProductUseCase.execute(productToCreate);

        //THEN
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Lampe");
        assertThat(result.getDescription()).isEqualTo("Lampe de chevet");
        assertThat(result.getPrice()).isEqualTo(500);
        assertThat(result.getStock()).isEqualTo(20L);

        verify(mockRepository).save(any());
    }

    @Test
    void shouldCreateProductFailedCauseOfPrice() {
        //GIVEN
        ProductDto productToCreate = new ProductDto();
        productToCreate.setTitle("Lampe");
        productToCreate.setDescription("Lampe de chevet");
        productToCreate.setPrice(0);
        productToCreate.setStock(20L);

        //WHEN THEN
        assertThatThrownBy(() -> createProductUseCase.execute(productToCreate))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le prix est incorrect");

        verify(mockRepository, never()).save(any());
    }

    @Test
    void shouldCreateProductFailedCauseOfTitle() {
        //GIVEN
        ProductDto productToCreate = new ProductDto();
        productToCreate.setTitle("La");
        productToCreate.setDescription("Lampe de chevet");
        productToCreate.setPrice(500);
        productToCreate.setStock(20L);

        //WHEN THEN
        assertThatThrownBy(() -> createProductUseCase.execute(productToCreate))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le titre est incorrect");

        verify(mockRepository, never()).save(any());
    }

    @Test
    void shouldCreateProductFailedCauseOfStock() {
        //GIVEN
        ProductDto productToCreate = new ProductDto();
        productToCreate.setTitle("Lampe");
        productToCreate.setDescription("Lampe de chevet");
        productToCreate.setPrice(500);
        productToCreate.setStock(0L);

        //WHEN THEN
        assertThatThrownBy(() -> createProductUseCase.execute(productToCreate))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le stock est incorrect");

        verify(mockRepository, never()).save(any());
    }
}