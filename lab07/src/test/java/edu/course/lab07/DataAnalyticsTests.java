package edu.course.lab07;

import org.junit.jupiter.api.Test;

import javax.xml.crypto.Data;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DataAnalyticsTests {
    @Test
    void filtersObservationsByStatus() {
        DataAnalytics analytics = new DataAnalytics();

        Observation observation1 = new Observation(
                "camera",
                "data-0001",
                64,
                Observation.Status.VALID
        );

        Observation observation2 = new Observation(
                "camera",
                "data-0002",
                32,
                Observation.Status.INVALID
        );

        Observation observation3 = new Observation(
                "camera",
                "data-0003",
                128,
                Observation.Status.VALID
        );

        List<Observation> observations = List.of(
                observation1,
                observation2,
                observation3
        );

        List<Observation> result = analytics.filterByStatus(
                observations,
                Observation.Status.VALID
        );

        assertEquals("data-0001", result.getFirst().getLabel());
        assertEquals("data-0003", result.get(1).getLabel());
        assertEquals(2, result.size());
    }

    @Test
    void returnsEmptyListWhenNoObservations() {
        DataAnalytics analytics = new DataAnalytics();
        List<Observation> observations = new ArrayList<>();

        List<Observation> result = analytics.filterByStatus(
                observations,
                Observation.Status.INVALID
        );
        assertTrue(result.isEmpty());
    }

    @Test
    void getNormalizedLabels() {
        List<Observation> observations = List.of(
                new Observation(
                        "camera",
                        " ZEBRA ",
                        128,
                        Observation.Status.VALID
                ),
                new Observation(
                        "camera",
                        "apple",
                        64,
                        Observation.Status.VALID
                ),
                new Observation(
                        "camera",
                        " BANANA ",
                        64,
                        Observation.Status.VALID
                )
        );

        DataAnalytics analytics = new DataAnalytics();

        assertEquals(
                List.of("apple", "banana", "zebra"),
                analytics.getNormalizedLabels(observations));
    }

    @Test
    void countBySource() {
        List<Observation> observations = List.of(
                new Observation(
                        "camera",
                        "zebra",
                        128,
                        Observation.Status.VALID
                ),
                new Observation(
                        "sensor",
                        "apple",
                        64,
                        Observation.Status.VALID
                ),
                new Observation(
                        "camera",
                        "banana",
                        64,
                        Observation.Status.VALID
                ),
                new Observation(
                        "api",
                        "bear",
                        32,
                        Observation.Status.VALID
                )
        );

        DataAnalytics analytics = new DataAnalytics();

        assertEquals(
                Map.of(
                        "camera", 2L,
                        "sensor", 1L,
                        "api", 1L
                ),
                analytics.countBySource(observations));
    }

    @Test
    void findsObservationWithMaxFeatureCount() {
        Observation observationA = new Observation(
                "camera",
                "observation1",
                32,
                Observation.Status.VALID
        );

        Observation observationB = new Observation(
                "camera",
                "observation2",
                128,
                Observation.Status.VALID
        );

        Observation observationC = new Observation(
                "camera",
                "observation3",
                64,
                Observation.Status.VALID
        );
        List<Observation> observations = List.of(
                observationA,
                observationB,
                observationC
        );

        DataAnalytics analytics = new DataAnalytics();

        Optional<Observation> result = analytics.findMaxFeatureCount(observations);
        assertTrue(result.isPresent());
        assertSame(observationB, result.orElseThrow());
    }

    @Test
    void returnsEmptyOptionalWhenNoObservations() {
        DataAnalytics analytics = new DataAnalytics();
        List<Observation> observations = new ArrayList<>();

        Optional<Observation> result = analytics.findMaxFeatureCount(observations);
        assertTrue(result.isEmpty());
    }

    @Test
    void sortsObservationsByFeatureCountAndSource() {

        DataAnalytics analytics = new DataAnalytics();

        Observation observationA = new Observation(
                "camera",
                "observation1",
                64,
                Observation.Status.VALID
        );

        Observation observationB = new Observation(
                "sensor",
                "observation2",
                32,
                Observation.Status.VALID
        );

        Observation observationC = new Observation(
                "api",
                "observation3",
                64,
                Observation.Status.VALID
        );

        Observation observationD = new Observation(
                "camera",
                "observation4",
                32,
                Observation.Status.VALID
        );

        List<Observation> observations = List.of(
                observationA,
                observationB,
                observationC,
                observationD
        );

        List<Observation> result = analytics.sortObservations(observations);

        assertEquals(
                List.of(observationD, observationB, observationC, observationA),
                result
        );
    }

    @Test
    void doesNotModifyOriginalList() {
        DataAnalytics analytics = new DataAnalytics();

        List<Observation> observations = new ArrayList<>();

        observations.add(new Observation(
                "api",
                "test01",
                64,
                Observation.Status.VALID
        ));
        observations.add(new Observation(
                "api",
                "test02",
                64,
                Observation.Status.VALID
        ));

        List<Observation> reference = new ArrayList<>(observations);

        analytics.sortObservations(observations);
        assertEquals(observations, reference);
    }

    @Test
    void handlesSingleObservation() {
        Observation observation = new Observation(
                "camera",
                "test01",
                64,
                Observation.Status.VALID
        );
        List<Observation> observations = List.of(observation);

        DataAnalytics analytics = new DataAnalytics();
        List<Observation> result = analytics.sortObservations(observations);

        assertEquals(result, observations);
    }
}
