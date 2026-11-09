package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SampleFileLoaderTest {
    @TempDir
    Path tempDir;

    @Test
    void fileReadingIsCorrect() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-102;dog;camera-2;32;WAITING"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(2, result.getSamples().size());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void readsCyrillicUnicode() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-203;кошка;camera-3;64;IN_PROGRESS",
                        "S-204;собака;camera-2;32;IN_PROGRESS"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals("кошка", result.getSamples().get(0).getLabel());
        assertEquals("собака", result.getSamples().get(1).getLabel());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void addsValidationErrorForEmptyField() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-203;;camera-3;64;IN_PROGRESS"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertTrue(result.getSamples().isEmpty());
        assertEquals("label", result.getErrors().get(0).getField());
        assertEquals("Got an empty field", result.getErrors().get(0).getMessage());
    }

    @Test
    void addsValidationErrorForWrongNumber() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-541;horse;camera-12;feh;READY"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertTrue(result.getSamples().isEmpty());
        assertEquals("featureCount", result.getErrors().get(0).getField());
        assertEquals("featureCount field is not a number", result.getErrors().get(0).getMessage());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void addsValidationErrorForUnknownStatus() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-541;horse;camera-12;64;UNKNOWN"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertTrue(result.getSamples().isEmpty());
        assertEquals("status", result.getErrors().get(0).getField());
        assertEquals("Invalid status value", result.getErrors().get(0).getMessage());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void addsValidationErrorForWrongAmountOfColumns() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-541;horse;camera-12;64"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertTrue(result.getSamples().isEmpty());
        assertEquals("columns", result.getErrors().get(0).getField());
        assertEquals("Expected 5 fields, got 4", result.getErrors().get(0).getMessage());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void addsSamplesAfterValidationError() throws IOException {
        Path file = tempDir.resolve("temp_data.txt");

        Files.write(
                file,
                List.of("id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-303;cat",
                        "S-404;cat;camera-3;error;IN_PROGRESS",
                        "S-102;dog;camera-2;32;WAITING"),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals("S-102", result.getSamples().get(1).getId());
        assertEquals(2, result.getErrors().size());
    }

    @Test
    void throwsDataLoadingExceptionForMissingFile() {
        Path file = tempDir.resolve("nonexistent.txt");
        SampleFileLoader loader = new SampleFileLoader();

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertInstanceOf(NoSuchFileException.class, exception.getCause());
    }
}
