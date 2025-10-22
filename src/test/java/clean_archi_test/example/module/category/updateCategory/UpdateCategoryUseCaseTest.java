package clean_archi_test.example.module.category.updateCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryDto;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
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
class UpdateCategoryUseCaseTest {

    @InjectMocks
    UpdateCategoryUseCase updateCategoryUseCase;

    @Mock
    CategoryRepository mockRepository;

    private CategoryDto buildDto(String title, String desc, String color) {
        CategoryDto dto = new CategoryDto();
        dto.setTitle(title);
        dto.setDescription(desc);
        dto.setColor(color);
        return dto;
    }

    @Test
    void shouldUpdateCategorySuccessfully() throws Exception {
        // GIVEN
        Category existing = new Category("Maison", "Tout pour la maison", "#FF0000");
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        CategoryDto change = buildDto("Jardin", "Tout pour le jardin", "#00FF00");

        // WHEN
        Category result = updateCategoryUseCase.execute(1L, change);

        // THEN
        assertThat(result).isSameAs(existing);
        assertThat(existing.getTitle()).isEqualTo("Jardin");
        assertThat(existing.getDescription()).isEqualTo("Tout pour le jardin");
        assertThat(existing.getColor()).isEqualTo("#00FF00");
        verify(mockRepository).findById(1L);
        verifyNoMoreInteractions(mockRepository);
    }

    @Test
    void shouldFailUpdateWhenCategoryNotFound() {
        // GIVEN
        when(mockRepository.findById(99L)).thenReturn(Optional.empty());
        CategoryDto change = buildDto("Jardin", "Tout pour le jardin", "#00FF00");

        // THEN
        assertThatThrownBy(() -> updateCategoryUseCase.execute(99L, change))
                .isInstanceOf(CategoryNotFoundException.class)
                .hasMessageContaining("Category with id : 99 not found");
        verify(mockRepository).findById(99L);
    }

    @Test
    void shouldFailUpdateCauseOfTitle() throws Exception {
        // GIVEN
        Category existing = new Category("Maison", "Tout pour la maison", "#FF0000");
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        CategoryDto change = buildDto("Ma", "Tout pour le jardin", "#00FF00");

        // THEN
        assertThatThrownBy(() -> updateCategoryUseCase.execute(1L, change))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le titre est incorrect");
        verify(mockRepository).findById(1L);
    }

    @Test
    void shouldFailUpdateCauseOfDescription() throws Exception {
        // GIVEN
        Category existing = new Category("Maison", "Tout pour la maison", "#FF0000");
        when(mockRepository.findById(1L)).thenReturn(Optional.of(existing));
        CategoryDto change = buildDto("Jardin", "To", "#00FF00");

        // THEN
        assertThatThrownBy(() -> updateCategoryUseCase.execute(1L, change))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("La description est incorrect");
        verify(mockRepository).findById(1L);
    }
}
