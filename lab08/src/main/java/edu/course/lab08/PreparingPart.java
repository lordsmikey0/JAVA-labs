package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class PreparingPart {
    public static List<Integer> executeCallable() throws InterruptedException, ExecutionException {
        Callable<Integer> task1 = () -> 10;
        Callable<Integer> task2 = () -> 20;
        Callable<Integer> task3 = () -> 30;

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            Future<Integer> result1 = executor.submit(task1);
            Future<Integer> result2 = executor.submit(task2);
            Future<Integer> result3 = executor.submit(task3);
            List<Integer> results = new ArrayList<>();

            results.add(result1.get());
            results.add(result2.get());
            results.add(result3.get());

            return results;
        } finally {
            executor.shutdown();
        }
    }
}
