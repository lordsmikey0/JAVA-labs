package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

public class PreparingPartTests {
    @Test
    public void shouldFindValueByAnotherBookWithSameIsbn() {
        Book book1 = new Book("123", "book_1");
        Book book2 = new Book("123", "book_2");

        Map<Book, String> library = new HashMap<>();
        library.put(book1 ,"manual");

        assertEquals("manual", library.get(book2));
    }

    @Test
    public void booksWithDifferentIsbnAreNotEqual() {
        Book book1 = new Book("123", "book_3");
        Book book2 = new Book("456", "book_4");

        assertFalse(book1.equals(book2));
    }
}