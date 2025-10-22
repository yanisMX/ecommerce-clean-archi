package clean_archi_test.example.module.category;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Category {

    @Id
    private Long id;

    private String title;

    private String description;

    private String color;

    public Category() {}

    public Category(String title, String description, String color) throws Exception {
        if (!checkTitleValidity(title)) {
            throw new Exception("Le titre est incorrect");
        }

        if (!checkDescriptionValidity(description)) {
            throw new Exception("La description est incorrect");
        }

        this.title = title;
        this.description = description;
        this.color = color;
    }

    public Category updateCategory(String title, String description, String color) throws Exception {
        if (!checkTitleValidity(title)) {
            throw new Exception("Le titre est incorrect");
        }

        if (!checkDescriptionValidity(description)) {
            throw new Exception("La description est incorrect");
        }

        this.title = title;
        this.description = description;
        this.color = color;
        return this;
    }

    private boolean checkTitleValidity(String title) {
        return title != null && title.length() > 2 && title.length() < 100;
    }

    private boolean checkDescriptionValidity(String desc) {
        return desc != null && desc.length() > 2 && desc.length() < 500;
    }
}
