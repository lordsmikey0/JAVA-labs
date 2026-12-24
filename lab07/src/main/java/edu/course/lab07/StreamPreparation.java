package edu.course.lab07;

import java.util.Comparator;
import java.util.List;

public class StreamPreparation {
    public List<String> transformList(List<String> words) {
        List<String> result = words.stream()
                .filter(s -> !s.isBlank())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .toList();
        return result;
    }
}
