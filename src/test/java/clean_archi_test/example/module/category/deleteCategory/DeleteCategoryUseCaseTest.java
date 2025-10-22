package clean_archi_test.example.module.category.deleteCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteCategoryUseCaseTest {

    private DeleteCategoryUseCase deleteCategoryUseCase;

    @Mock
    CategoryRepository mockRepository;

    @BeforeEach
    void setUp() {
        deleteCategoryUseCase = new DeleteCategoryUseCase();
        deleteCategoryUseCase.setRepository(mockRepository);
    }

    @Test
    void shouldDeleteCategorySuccessfully() throws Exception {
        // GIVEN
        Category existing = new Category("Maison", "Tout pour la maison", "#FF0000");
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));

        // WHEN
        deleteCategoryUseCase.execute(1L);

        // THEN
        verify(mockRepository).findById(1L);
        verify(mockRepository).delete(existing);
    }

    @Test
    void shouldFailDeleteWhenCategoryNotFound() {
        // GIVEN
        when(mockRepository.findById(99L)).thenReturn(Optional.empty());

        // THEN
        assertThatThrownBy(() -> deleteCategoryUseCase.execute(99L))
                .isInstanceOf(CategoryNotFoundException.class)
                .hasMessageContaining("Category with id : 99 not found");
        verify(mockRepository).findById(99L);
        verify(mockRepository, never()).delete(any());
    }
}
