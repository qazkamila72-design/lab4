package cafeteria;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Meal {
    private BigDecimal price;
    private MealCategory category;
    private List<String> allergenList = new ArrayList<>();

    public Meal(BigDecimal price, MealCategory category) {
        this.price = price;
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public MealCategory getCategory() {
        return category;
    }

    public List<String> getAllergenList() {
        return allergenList;
    }

    public void addAllergen(String allergen) {
        if (allergen != null && !allergen.isBlank() && !allergenList.contains(allergen)) {
            allergenList.add(allergen);
        }
    }
}
