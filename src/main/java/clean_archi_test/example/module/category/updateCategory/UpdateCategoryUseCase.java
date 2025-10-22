package clean_archi_test.example.module.category.updateCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryDto;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateCategoryUseCase {

    private final CategoryRepository categoryRepository;

    public UpdateCategoryUseCase(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category execute(Long id, CategoryDto change) throws Exception {
        Category toUpdate = this.categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
        return toUpdate.updateCategory(change.getTitle(), change.getDescription(), change.getColor());
    }
}
