package clean_archi_test.example.module.category.readCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ReadCategoryUseCase implements ReadCategoryInterface {

    private final CategoryRepository categoryRepository;

    public Category executeForReadOneCategory(Long id) {
        return this.categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
    }

    public List<Category> executeForReadAllCategories() {
        return (List<Category>) this.categoryRepository.findAll();
    }
}
