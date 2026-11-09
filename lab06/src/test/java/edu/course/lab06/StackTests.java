package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

public class StackTests {
    @Test
    void addsNewStringObject() {
        Stack<String> stack = new Stack<>();
        stack.push("test");

        assertEquals(1, stack.size());
        assertEquals("test", stack.peek());
    }

    @Test
    void addsNewIntegerObject() {
        Stack<Integer> stack = new Stack<>();
        stack.push(15);

        assertEquals(1, stack.size());
        assertEquals(15, stack.peek());
    }

    @Test
    void followsLifoOrder() {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(30, stack.peek());
        assertEquals(3, stack.size());

        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());

        assertTrue(stack.isEmpty());
    }

    @Test
    void popsLastObject() {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(3, stack.size());
        assertEquals(30, stack.pop());
        assertEquals(2, stack.size());

    }

    @Test
    void returnsCorrectSize() {
        Stack<Integer> stack = new Stack<>();

        stack.push(999);
        stack.push(999);
        stack.push(999);
        stack.push(999);

        assertEquals(4, stack.size());
    }

    @Test
    void returnsIsEmpty() {
        Stack<Integer> stack = new Stack<>();

        assertTrue(stack.isEmpty());
    }

    @Test
    void peekReturnsCorrectValue() {
        Stack<String> stack = new Stack<>();

        stack.push("hello");
        stack.push("hello");
        stack.push("hello");
        stack.push("hello");
        stack.push("hello");
        stack.push("world");

        assertEquals("world", stack.peek());
    }

    @Test
    void throwsExceptionForPushingNull() {
        Stack<String> stack = new Stack<>();

        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    @Test
    void throwsExceptionForPeekingFromAnEmptyArrayList() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, () -> stack.peek());
    }

    @Test
    void throwsExceptionForPoppingFromAnEmptyArrayList() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, () -> stack.pop());
    }
}
