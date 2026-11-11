package edu.course.lab07;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Steam {
    public List<String> transformList(List<String> words) {
        // List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));

        List<String> result = words.stream()
                .filter(s -> !s.isBlank())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .toList();

        return result;
    }
}
