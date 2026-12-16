package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoxGenericTests {

    @Test
    void createsNewObject() {
        Box<String> box = new Box<>("Hello world");
        assertEquals("Hello world", box.get());

        // box.set(123); // Ошибка компиляции. ожидается String, получен int.
    }

    @Test
    void setsNewStringValue() {
        Box<String> box = new Box<>("test 1");
        box.set("test 2");
        assertEquals("test 2", box.get());
    }

    @Test
    void setsNewIntegerValue() {
        Box<Integer> box = new Box<>(42);
        assertEquals(42, box.get());

        box.set(100);
        assertEquals(100, box.get());
    }

}
