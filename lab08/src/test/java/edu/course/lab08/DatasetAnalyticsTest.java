package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class DatasetAnalyticsTest {

    @Test
    void calculatesStatisticsAndKeepsResultsAfterInvalidPart()
            throws InterruptedException {
        List<TaskResult<DatasetAnalytics.Statistics>> results =
                new DatasetAnalytics().analyze(List.of(
                        new double[]{10, 20, 30},
                        new double[0],
                        new double[]{5, 15, 25}
                ));

        assertEquals(3, results.size());
        assertEquals(new DatasetAnalytics.Statistics(60, 20), results.get(0).value());

        assertFalse(results.get(1).isSuccess());
        assertInstanceOf(IllegalArgumentException.class, results.get(1).error());

        assertEquals(new DatasetAnalytics.Statistics(45, 15), results.get(2).value());
    }
}