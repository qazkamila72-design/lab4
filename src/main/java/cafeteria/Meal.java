package cafeteria;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Meal {
    private BigDecimal price;
    private MealCategory category;
    private List<String> allergenList = new ArrayList<>();

    public Meal(BigDecimal price, MealCategory category) {
        setPrice(price);
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Баға теріс болмауы керек");
        }
        this.price = price;
    }

    public BigDecimal getPriceWithTax(BigDecimal taxRate) {
        return price.add(price.multiply(taxRate));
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
