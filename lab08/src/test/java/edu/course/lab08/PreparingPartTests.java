package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;

public class PreparingPartTests {
    @Test
    void returnsCorrectResult() throws ExecutionException, InterruptedException {
        PreparingPart preparing = new PreparingPart();
        List<Integer> result = preparing.executeCallable();

        assertEquals(List.of(10, 20, 30), result);
    }
}
