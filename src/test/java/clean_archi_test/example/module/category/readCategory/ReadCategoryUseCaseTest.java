package clean_archi_test.example.module.category.readCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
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
class ReadCategoryUseCaseTest {

    @InjectMocks
    ReadCategoryUseCase readCategoryUseCase;

    @Mock
    CategoryRepository mockRepository;

    @Test
    void shouldReadOneCategorySuccessfully() throws Exception {
        // GIVEN
        Category stored = new Category("Maison", "Tout pour la maison", "#FF0000");
        when(mockRepository.findById(1L)).thenReturn(Optional.of(stored));

        // WHEN
        Category result = readCategoryUseCase.executeForReadOneCategory(1L);

        // THEN
        assertThat(result).isSameAs(stored);
        verify(mockRepository).findById(1L);
    }

    @Test
    void shouldThrowWhenReadingOneCategoryThatDoesNotExist() {
        // GIVEN
        when(mockRepository.findById(42L)).thenReturn(Optional.empty());

        // THEN
        assertThatThrownBy(() -> readCategoryUseCase.executeForReadOneCategory(42L))
                .isInstanceOf(CategoryNotFoundException.class)
                .hasMessageContaining("Category with id : 42 not found");
        verify(mockRepository).findById(42L);
    }

    @Test
    void shouldReadAllCategoriesSuccessfully() throws Exception {
        // GIVEN
        Category c1 = new Category("Maison", "Tout pour la maison", "#FF0000");
        Category c2 = new Category("Jardin", "Tout pour le jardin", "#00FF00");
        when(mockRepository.findAll()).thenReturn(Arrays.asList(c1, c2));

        // WHEN
        List<Category> results = readCategoryUseCase.executeForReadAllCategories();

        // THEN
        assertThat(results).hasSize(2).containsExactly(c1, c2);
        verify(mockRepository).findAll();
    }
}
