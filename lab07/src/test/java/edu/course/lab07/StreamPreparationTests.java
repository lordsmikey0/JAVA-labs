package edu.course.lab07;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class StreamPreparationTests {
    @Test
    void returnsExceptedResult() {
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        StreamPreparation prep = new StreamPreparation();

        assertEquals(new ArrayList<>(List.of("API", "GIT", "JAVA", "MAVEN")), prep.transformList(words));
    }

    @Test
    void doesntChangeOriginalList() {
        List<String> words = new ArrayList<>(List.of("test", "", "", "hello", "java"));
        StreamPreparation prep = new StreamPreparation();

        List<String> reference = new ArrayList<>(words);
        prep.transformList(words);

        assertEquals(words, reference);
    }
}
