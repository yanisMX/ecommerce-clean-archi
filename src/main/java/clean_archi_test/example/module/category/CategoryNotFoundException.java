package clean_archi_test.example.module.category;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(Long id) {
        super("Category with id : " + id + " not found");
    }
}
