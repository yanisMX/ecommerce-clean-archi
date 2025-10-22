package clean_archi_test.example.module.product.updateProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductDto;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateProductUseCaseTest {

    @InjectMocks
    UpdateProductUseCase updateProductUseCase;

    @Mock
    ProductRepository mockRepository;

    private ProductDto buildDto(String title, String desc, int price, Long stock) {
        ProductDto dto = new ProductDto();
        dto.setTitle(title);
        dto.setDescription(desc);
        dto.setPrice(price);
        dto.setStock(stock);
        return dto;
    }

    @Test
    void shouldUpdateProductSuccessfully() throws Exception {
        // GIVEN
        Product existingProduct = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        ProductDto change = buildDto("Lampe LED", "Lampe de bureau", 700, 10L);

        // WHEN
        Product result = updateProductUseCase.execute(1L, change);

        // THEN
        assertThat(result).isSameAs(existingProduct);
        assertThat(existingProduct.getTitle()).isEqualTo("Lampe LED");
        assertThat(existingProduct.getDescription()).isEqualTo("Lampe de bureau");
        assertThat(existingProduct.getPrice()).isEqualTo(700);
        assertThat(existingProduct.getStock()).isEqualTo(10L);
        verify(mockRepository).findById(1L);
        verifyNoMoreInteractions(mockRepository);
    }

    @Test
    void shouldFailUpdateWhenProductNotFound() {
        // GIVEN
        when(mockRepository.findById(99L)).thenReturn(Optional.empty());
        ProductDto change = buildDto("Lampe LED", "Lampe de bureau", 700, 10L);

        // THEN
        assertThatThrownBy(() -> updateProductUseCase.execute(99L, change))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("Product with id : 99 not found");
        verify(mockRepository).findById(99L);
    }

    @Test
    void shouldFailUpdateCauseOfPrice() throws Exception {
        // GIVEN
        Product existing = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        ProductDto change = buildDto("Lampe LED", "Lampe de bureau", 0, 10L);

        // THEN
        assertThatThrownBy(() -> updateProductUseCase.execute(1L, change))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le prix est incorrect");
        verify(mockRepository).findById(1L);
    }

    @Test
    void shouldFailUpdateCauseOfTitle() throws Exception {
        // GIVEN
        Product existing = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        ProductDto change = buildDto("La", "Lampe de bureau", 700, 10L);

        // THEN
        assertThatThrownBy(() -> updateProductUseCase.execute(1L, change))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le titre est incorrect");
        verify(mockRepository).findById(1L);
    }

    @Test
    void shouldFailUpdateCauseOfStock() throws Exception {
        // GIVEN
        Product existing = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        ProductDto change = buildDto("Lampe LED", "Lampe de bureau", 700, 0L);

        // THEN
        assertThatThrownBy(() -> updateProductUseCase.execute(1L, change))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le stock est incorrect");
        verify(mockRepository).findById(1L);
    }
}
