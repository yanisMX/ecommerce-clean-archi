package clean_archi_test.example.module.product;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private int price;

    private Long stock;

    public Product() {}

    public Product(String title, String description, int price, Long stock) throws Exception {
        if(!checkTitleValidity(title)){
            throw new Exception("Le titre est incorrect");
        }

        if(!checkDescriptionValidity(description)){
            throw new Exception("La description est incorrect");
        }

        if(!checkPriceValidity(price)){
            throw new Exception("Le prix est incorrect");
        }

        if(!checkStockValidity(stock)){
            throw new Exception("Le stock est incorrect");
        }

        this.title = title;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }


    public Product updateProduct(String title, String description, int price, Long stock) throws Exception {
        if(!checkTitleValidity(title)){
            throw new Exception("Le titre est incorrect");
        }

        if(!checkDescriptionValidity(description)){
            throw new Exception("La description est incorrect");
        }

        if(!checkPriceValidity(price)){
            throw new Exception("Le prix est incorrect");
        }

        if(!checkStockValidity(stock)){
            throw new Exception("Le stock est incorrect");
        }

        this.title = title;
        this.description = description;
        this.price = price;
        this.stock = stock;

        return this;
    }



    private boolean checkTitleValidity(String title){
        return title.length() > 2 && title.length() < 100;
    }

    private boolean checkDescriptionValidity(String desc){
        return desc.length() > 2 && desc.length() < 500;
    }

    private boolean checkPriceValidity(int price){
        return price > 0 && price < 30000;
    }

    private boolean checkStockValidity(Long stock){
        return stock > 0;
    }


}
