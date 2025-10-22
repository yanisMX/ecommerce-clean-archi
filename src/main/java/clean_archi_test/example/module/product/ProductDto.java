package clean_archi_test.example.module.product;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

    private String title;

    private String description;

    private int price;

    private Long stock;

}
