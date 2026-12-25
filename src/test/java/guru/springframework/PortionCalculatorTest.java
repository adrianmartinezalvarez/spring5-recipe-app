package guru.springframework;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PortionCalculatorTest {
    private final PortionCalculator service = new PortionCalculator();

    @Test
    void scalesEveryWeightFromTheOriginalRecipe() {
        assertEquals(5, service.scale(1).size());
        assertEquals(600, service.scale(4).getFirst().grams());
        assertEquals(60, service.scale(12).getLast().grams());
        assertEquals(150, service.scale(1).getFirst().grams());
    }

    @Test
    void rejectsAmountsOutsideTheRecipeRange() {
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> service.scale(0));
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> service.scale(13));
    }
}
