package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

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
        // Создание файла
        // Чтение файла
        // Проверка содержимого
    }

    @Test
    void shouldThrowOnInvalidNumber() throws IOException {
        // Создание файла
        // Чтение файла
        // Преобразование строк в int
        // Проверка NumberFormatException
    }
}
