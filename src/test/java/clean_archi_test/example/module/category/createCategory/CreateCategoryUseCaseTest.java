package clean_archi_test.example.module.category.createCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryDto;
import clean_archi_test.example.module.category.CategoryRepository;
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
class CreateCategoryUseCaseTest {

    @InjectMocks
    CreateCategoryUseCase createCategoryUseCase;

    @Mock
    CategoryRepository mockRepository;

    @Test
    void shouldCreateCategorySuccessfully() throws Exception {
        // GIVEN
        CategoryDto dto = new CategoryDto();
        dto.setTitle("Maison");
        dto.setDescription("Tout pour la maison");
        dto.setColor("#FF0000");

        // WHEN
        Category result = createCategoryUseCase.execute(dto);

        // THEN
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Maison");
        assertThat(result.getDescription()).isEqualTo("Tout pour la maison");
        assertThat(result.getColor()).isEqualTo("#FF0000");
        verify(mockRepository).save(any());
    }

    @Test
    void shouldFailCreateCauseOfTitle() {
        // GIVEN
        CategoryDto dto = new CategoryDto();
        dto.setTitle("Ma");
        dto.setDescription("Tout pour la maison");
        dto.setColor("#FF0000");

        // THEN
        assertThatThrownBy(() -> createCategoryUseCase.execute(dto))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le titre est incorrect");
        verify(mockRepository, never()).save(any());
    }

    @Test
    void shouldFailCreateCauseOfDescription() {
        // GIVEN
        CategoryDto dto = new CategoryDto();
        dto.setTitle("Maison");
        dto.setDescription("To");
        dto.setColor("#FF0000");

        // THEN
        assertThatThrownBy(() -> createCategoryUseCase.execute(dto))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("La description est incorrect");
        verify(mockRepository, never()).save(any());
    }

    @Test
    void shouldFailCreateCauseOfMaxLengths() {
        // GIVEN
        CategoryDto dto = new CategoryDto();
        dto.setTitle("x".repeat(100)); // invalid, must be < 100
        dto.setDescription("ok");
        dto.setColor("#FF0000");

        // THEN
        assertThatThrownBy(() -> createCategoryUseCase.execute(dto))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("Le titre est incorrect");

        // GIVEN 2
        dto.setTitle("Valide");
        dto.setDescription("x".repeat(500)); // invalid, must be < 500

        // THEN 2
        assertThatThrownBy(() -> createCategoryUseCase.execute(dto))
                .isInstanceOf(Exception.class)
                .hasMessageContaining("La description est incorrect");

        verify(mockRepository, never()).save(any());
    }
}
