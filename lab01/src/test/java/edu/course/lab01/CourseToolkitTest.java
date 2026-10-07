package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void returnsTrueForZero() {
        boolean result = CourseToolkit.isEven(0);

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

    // Тесты для isPalindrome
    @Test
    void returnsTrueForPalindrome() {
        boolean result = CourseToolkit.isPalindrome("lol");

        assertTrue(result);
    }

    @Test
    void returnsFalseForNotPalindrome() {
        boolean result = CourseToolkit.isPalindrome("Java");

        assertFalse(result);
    }

    @Test
    void returnsTrueForOneSymbol() {
        boolean result = CourseToolkit.isPalindrome("O");

        assertTrue(result);
    }

    @Test
    void palindromeThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.isPalindrome(null));
    }

    // Тесты для average
    @Test
    void returnsAverage() {
        assertEquals(3.0, CourseToolkit.average(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    void returnsAverageForNegativeNums() {
        assertEquals(-4.0, CourseToolkit.average(new int[]{-2, -4, -6}));
    }

    @Test
    void averageThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> CourseToolkit.average(null));
    }

}
