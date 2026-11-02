package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PreparingPartTests {
    @Test
    public void noDiscountReturnsOriginalPrice() {
        NoDiscount policy = new NoDiscount();

        assertEquals(100.0, policy.apply(100.0));
    }

    @Test
    public void discountReducesPrice() {
        PercentDiscount policy = new PercentDiscount(20);

        assertEquals(80.0, policy.apply(100.0));
    }

    @Test
    public void priceCalculatorWorksProperly() {
        PriceCalculator noDiscount = new PriceCalculator(new NoDiscount());
        PriceCalculator withDiscount = new PriceCalculator(new PercentDiscount(50));

        assertEquals(100.0, noDiscount.calculate(100.0));
        assertEquals(50.0, withDiscount.calculate(100.0));
    }

    @Test
    public void percentDiscountRejectsNegativePercent() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-10.0));
    }

    @Test
    public void percentDiscountRejectsPercentBiggerThan100() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(110.0));
    }

    @Test
    public void noDiscountPolicyRejectsNegativePrice() {
        NoDiscount policy = new NoDiscount();

        assertThrows(IllegalArgumentException.class, () -> policy.apply(-25.0));
    }

    @Test
    public void percentDiscountRejectsNegativePrice() {
        PercentDiscount policy = new PercentDiscount(25.0);

        assertThrows(IllegalArgumentException.class, () -> policy.apply(-90.0));
    }

    @Test
    public void priceCalculatorRejectsNullPolicy() {
        assertThrows(IllegalArgumentException.class, () -> new PriceCalculator(null));
    }
}
