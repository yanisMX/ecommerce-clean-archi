package clean_archi_test.example.module.category.readCategory;

import clean_archi_test.example.module.category.Category;

import java.util.List;

public interface ReadCategoryInterface {
    Category executeForReadOneCategory(Long id);
    List<Category> executeForReadAllCategories();
}
