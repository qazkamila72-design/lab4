package cafeteria;

import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private final List<Meal> meals = new ArrayList<>();

    public void addMeal(Meal meal) {
        meals.add(meal);
    }

    public List<Meal> getAllMeals() {
        return new ArrayList<>(meals);
    }

    public boolean isAvailable(Meal meal, int stock, int hour) {
        return meal != null && stock > 0;
    }
}
