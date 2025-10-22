package clean_archi_test.example.module.category.deleteCategory;

import clean_archi_test.example.module.category.Category;
import clean_archi_test.example.module.category.CategoryNotFoundException;
import clean_archi_test.example.module.category.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteCategoryUseCase {

    private CategoryRepository categoryRepository;

    public void setRepository(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public void execute(Long id){
        Category found = this.categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
        this.categoryRepository.delete(found);
    }
}
