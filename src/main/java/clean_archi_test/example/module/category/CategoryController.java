package clean_archi_test.example.module.category;

import clean_archi_test.example.module.category.createCategory.CreateCategoryUseCase;
import clean_archi_test.example.module.category.deleteCategory.DeleteCategoryUseCase;
import clean_archi_test.example.module.category.readCategory.ReadCategoryInterface;
import clean_archi_test.example.module.category.updateCategory.UpdateCategoryUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CreateCategoryUseCase createCategoryUseCase;

    private final ReadCategoryInterface readCategoryUseCase;

    private final UpdateCategoryUseCase updateCategoryUseCase;

    private final DeleteCategoryUseCase deleteCategoryUseCase;

    public CategoryController(CreateCategoryUseCase createCategoryUseCase,
                              ReadCategoryInterface readCategoryUseCase,
                              UpdateCategoryUseCase updateCategoryUseCase,
                              DeleteCategoryUseCase deleteCategoryUseCase) {
        this.createCategoryUseCase = createCategoryUseCase;
        this.readCategoryUseCase = readCategoryUseCase;
        this.updateCategoryUseCase = updateCategoryUseCase;
        this.deleteCategoryUseCase = deleteCategoryUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> findById(@PathVariable Long id) {
        Category category = this.readCategoryUseCase.executeForReadOneCategory(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/")
    public ResponseEntity<List<Category>> findAll() {
        List<Category> categories = this.readCategoryUseCase.executeForReadAllCategories();
        return ResponseEntity.ok(categories);
    }

    @PostMapping("/")
    public ResponseEntity<Category> createCategory(@RequestBody CategoryDto dto) throws Exception {
        Category category = this.createCategoryUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody CategoryDto dto) throws Exception {
        Category category = this.updateCategoryUseCase.execute(id, dto);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        this.deleteCategoryUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
