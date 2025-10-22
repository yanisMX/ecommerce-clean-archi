package clean_archi_test.example.module.product.readProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReadProductUseCaseTest {

    @InjectMocks
    ReadProductUseCase readProductUseCase;

    @Mock
    ProductRepository mockRepository;

    @Test
    void shouldReadOneProductSuccessfully() throws Exception {
        // GIVEN
        Product productToFind = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(productToFind));

        // WHEN
        Product result = readProductUseCase.executeForReadOneProduct(1L);

        // THEN
        assertThat(result).isSameAs(productToFind);
        verify(mockRepository).findById(1L);
    }

    @Test
    void shouldThrowWhenReadingOneProductThatDoesNotExist() {
        // GIVEN
        when(mockRepository.findById(42L)).thenReturn(Optional.empty());

        // WHEN THEN
        assertThatThrownBy(() -> readProductUseCase.executeForReadOneProduct(42L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("Product with id : 42 not found");
        verify(mockRepository).findById(42L);
    }

    @Test
    void shouldReadAllProductsSuccessfully() throws Exception {
        // GIVEN
        Product p1 = new Product("Lampe", "Lampe de chevet", 500, 20L);
        Product p2 = new Product("Table", "Table basse", 1200, 5L);
        when(mockRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        // WHEN
        List<Product> results = readProductUseCase.executeForReadAllProducts();

        // THEN
        assertThat(results).hasSize(2).containsExactly(p1, p2);
        verify(mockRepository).findAll();
    }
}
