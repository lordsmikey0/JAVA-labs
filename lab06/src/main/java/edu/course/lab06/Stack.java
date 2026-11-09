package edu.course.lab06;

import java.sql.Array;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Stack<T> {
    private final ArrayList<T> list;

    public Stack() {
        this.list = new ArrayList<>();
    }

    public void push(T value) {
        if (value == null) {
            throw new IllegalArgumentException("[ERROR] value must not be null");
        }
        list.add(value);
    }

    public T pop() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("[ERROR] can't pop element from an empty ArrayList");
        }
        T value = list.getLast();
        list.removeLast();

        return value;
    }

    public T peek() {
        if (list.isEmpty()) {
            throw new NoSuchElementException("[ERROR] can't peek from an empty ArrayList");
        }
        return list.getLast();
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
