package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseToolkitTest {


    // Тесты для isEven
    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNegativeNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

    // Тесты для isPrime
    @Test
    void returnsTrueForPrimeNumber() {
        boolean result = CourseToolkit.isPrime(11);

        assertTrue(result);
    }

    @Test
    void returnsFalseForCompositeNumber() {
        boolean result = CourseToolkit.isPrime(4);

        assertFalse(result);
    }

    @Test
    void returnsTrueForTwo() {
        boolean result = CourseToolkit.isPrime(2);

        assertTrue(result);
    }

    @Test
    void returnsFalseForNegatives() {
        boolean result = CourseToolkit.isPrime(-2);

        assertFalse(result);
    }

    @Test
    void returnsFalseForOne() {
        boolean result = CourseToolkit.isPrime(1);

        assertFalse(result);
    }
}
