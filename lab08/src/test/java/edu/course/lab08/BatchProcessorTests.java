package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void returnsEmptyListSequentially() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(List.of(), x -> x * 2);

        assertTrue(result.isEmpty());
    }

    @Test
    void processesAllInputsSequentially() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(
                        List.of(10, 20, 30),
                        x -> x * 2
                );

        assertEquals(3, result.size());

        assertAll(
                () -> assertEquals(20, result.get(0).value()),
                () -> assertEquals(40, result.get(1).value()),
                () -> assertEquals(60, result.get(2).value())
        );

        for (int i = 0; i < result.size(); i++) {
            assertTrue(result.get(i).isSuccess());
            assertEquals(i, result.get(i).index());
        }
    }

    @Test
    void preservesOtherResultsOnFailureSequentially() {
        List<TaskResult<Integer>> result =
                processor.processSequentially(
                        List.of(10, 0, 20),
                        x -> 100 / x
                );

        assertEquals(3, result.size());

        assertAll(
                () -> assertEquals(10, result.get(0).value()),
                () -> assertTrue(result.get(0).isSuccess()),
                () -> assertEquals(0, result.get(0).index()),

                () -> assertFalse(result.get(1).isSuccess()),
                () -> assertEquals(1, result.get(1).index()),
                () -> assertInstanceOf(
                        ArithmeticException.class,
                        result.get(1).error()
                ),

                () -> assertEquals(5, result.get(2).value()),
                () -> assertTrue(result.get(2).isSuccess()),
                () -> assertEquals(2, result.get(2).index())
        );
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> inputs = new ArrayList<>(List.of(10, 20, 30));
        List<Integer> original = List.copyOf(inputs);

        processor.processSequentially(inputs, x -> x * 2);

        assertEquals(original, inputs);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            processor.processConcurrently(inputs, x -> x * 2, executor);
            assertEquals(original, inputs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            fail("Test was interrupted", e);
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void returnsEmptyListConcurrently() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(),
                            x -> x * 2,
                            executor
                    );

            assertTrue(result.isEmpty());
        } finally {
            executor.shutdown();
            assertTrue(executor.isShutdown());
        }
    }

    @Test
    void processesAllInputsConcurrently() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(10, 20, 30),
                            x -> x * 2,
                            executor
                    );

            assertEquals(3, result.size());

            for (int i = 0; i < result.size(); i++) {
                assertTrue(result.get(i).isSuccess());
                assertEquals(i, result.get(i).index());
                assertEquals((i + 1) * 20, result.get(i).value());
            }

            assertFalse(executor.isShutdown());
        } finally {
            executor.shutdown();
            assertTrue(executor.isShutdown());
        }
    }

    @Test
    void preservesOtherResultsOnFailureConcurrently()
            throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(10, 0, 20),
                            x -> 100 / x,
                            executor
                    );

            assertEquals(3, result.size());

            assertAll(
                    () -> assertEquals(10, result.get(0).value()),
                    () -> assertTrue(result.get(0).isSuccess()),

                    () -> assertFalse(result.get(1).isSuccess()),
                    () -> assertEquals(1, result.get(1).index()),
                    () -> assertInstanceOf(
                            ArithmeticException.class,
                            result.get(1).error()
                    ),

                    () -> assertEquals(5, result.get(2).value()),
                    () -> assertTrue(result.get(2).isSuccess())
            );
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void preservesInputOrderConcurrently() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        CountDownLatch firstTaskCanFinish = new CountDownLatch(1);

        try {
            List<TaskResult<Integer>> result =
                    processor.processConcurrently(
                            List.of(0, 1, 2),
                            x -> {
                                if (x == 0) {
                                    firstTaskCanFinish.await();
                                } else if (x == 2) {
                                    firstTaskCanFinish.countDown();
                                }
                                return x * 10;
                            },
                            executor
                    );

            assertAll(
                    () -> assertEquals(0, result.get(0).value()),
                    () -> assertEquals(10, result.get(1).value()),
                    () -> assertEquals(20, result.get(2).value())
            );
        } finally {
            executor.shutdown();
        }
    }
}
