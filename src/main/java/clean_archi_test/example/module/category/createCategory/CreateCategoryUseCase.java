package clean_archi_test.example.module.category.createCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryDto;
import clean_archi_test.example.module.category.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCategoryUseCase {

    private final CategoryRepository categoryRepository;

    public CreateCategoryUseCase(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category execute(CategoryDto dto) throws Exception {
        Category toCreate = new Category(dto.getTitle(), dto.getDescription(), dto.getColor());
        categoryRepository.save(toCreate);
        return toCreate;
    }
}
