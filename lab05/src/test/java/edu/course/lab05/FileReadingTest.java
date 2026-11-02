package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileReadingTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldReadNumbersFromFile() throws IOException {
        Path file = tempDir.resolve("numbers.txt");

        Files.write(
                file,
                List.of("10", "bad", "20"),
                StandardCharsets.UTF_8
        );

        assertTrue(Files.exists(file));

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertEquals(List.of("10", "bad", "20"), lines);
    }

    @Test
    void shouldThrowOnInvalidNumber() throws IOException {
        Path file = tempDir.resolve("numbers.txt");

        Files.write(
                file,
                List.of("10", "2", "1", "83", "bad"),
                StandardCharsets.UTF_8
        );


        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        assertThrows(NumberFormatException.class, () -> {
            for (int i = 0; i < lines.size(); i++) {
                int value = Integer.parseInt(lines.get(i));
            }
        });

    }
}
