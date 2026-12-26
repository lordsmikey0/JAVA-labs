package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class DatasetAnalytics {

    public record Statistics(double sum, double average) {}

    public List<TaskResult<Statistics>> analyze(List<double[]> parts)
            throws InterruptedException {
        BatchProcessor<double[], Statistics> processor = new BatchProcessor<>();
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            return processor.processConcurrently(parts, values -> {
                if (values.length == 0) {
                    throw new IllegalArgumentException("Dataset part is empty");
                }

                double sum = 0;
                for (double value : values) {
                    sum += value;
                }

                return new Statistics(sum, sum / values.length);
            }, executor);
        } finally {
            executor.shutdown();
        }
    }
}