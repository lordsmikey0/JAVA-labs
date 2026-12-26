package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/** Учебный каркас: оба метода реализует студент в ЛР 8. */
public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {
        List<TaskResult<R>> output = new ArrayList<>();

        for (int i = 0; i < inputs.size(); i++) {
            T value = inputs.get(i);
            try {
                R result = function.apply(value);
                output.add(TaskResult.success(i, result));
            } catch (Exception e) {
                output.add(TaskResult.failure(i, e));
            }
        }

        return output;
    }

    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {

        List<TaskResult<R>> output = new ArrayList<>();
        List<Future<TaskResult<R>>> futures = new ArrayList<>();

        for (int i = 0; i < inputs.size(); i++) {
            T value = inputs.get(i);
            int index = i;

            Callable<TaskResult<R>> task = () -> {
                try {
                    R result = function.apply(value);
                    return TaskResult.success(index, result);
                } catch (Exception e) {
                    return TaskResult.failure(index, e);
                }
            };

            Future<TaskResult<R>> future = executor.submit(task);
            futures.add(future);
        }

        for (int j = 0; j < futures.size(); j++) {
            try {
                output.add(futures.get(j).get());
            } catch (ExecutionException e) {
                throw new IllegalStateException("Task execution failed", e);
            }
        }

        return output;
    }
}
