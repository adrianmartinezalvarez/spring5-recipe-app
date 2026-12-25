package guru.springframework;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
class PortionCalculator {
    public record Ingredient(String name, int grams) {}

    private static final List<Ingredient> PER_PERSON = List.of(
            new Ingredient("Cooked rice", 150),
            new Ingredient("Cooked black beans", 100),
            new Ingredient("Diced bell pepper", 40),
            new Ingredient("Lime juice", 10),
            new Ingredient("Olive oil", 5));

    List<Ingredient> scale(int servings) {
        if (servings < 1 || servings > 12) {
            throw new IllegalArgumentException("Choose between 1 and 12 servings.");
        }
        return PER_PERSON.stream()
                .map(item -> new Ingredient(item.name(), item.grams() * servings))
                .toList();
    }
}
