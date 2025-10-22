package clean_archi_test.example.module.product.deleteProduct;

import clean_archi_test.example.module.product.Product;
import clean_archi_test.example.module.product.ProductNotFoundException;
import clean_archi_test.example.module.product.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteProductUseCaseTest {

    private DeleteProductUseCase deleteProductUseCase;

    @Mock
    ProductRepository mockRepository;

    @BeforeEach
    void setUp() {
        deleteProductUseCase = new DeleteProductUseCase();
        deleteProductUseCase.setRepository(mockRepository);
    }

    @Test
    void shouldDeleteProductSuccessfully() throws Exception {
        // GIVEN
        Product existing = new Product("Lampe", "Lampe de chevet", 500, 20L);
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));

        // WHEN
        deleteProductUseCase.execute(1L);

        // THEN
        verify(mockRepository).findById(1L);
        verify(mockRepository).delete(existing);
    }

    @Test
    void shouldFailDeleteWhenProductNotFound() {
        // GIVEN
        when(mockRepository.findById(99L)).thenReturn(Optional.empty());

        // WHEN THEN
        assertThatThrownBy(() -> deleteProductUseCase.execute(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("Product with id : 99 not found");

        verify(mockRepository).findById(99L);
        verify(mockRepository, never()).delete(any());
    }
}
