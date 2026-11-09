package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class ObservationAnalyticsTest {
    @Test
    void countByStatus() {
        List<Observation> observations = List.of(
                new Observation(1, Observation.Status.VALID, "CSV", 5),
                new Observation(2, Observation.Status.INVALID, "API", 10),
                new Observation(3, Observation.Status.VALID, "CSV", 8),
                new Observation(4, Observation.Status.INVALID, "API", 22),
                new Observation(5, Observation.Status.INVALID, "API", 11)
        );

        Map<Observation.Status, Integer> sources = ObservationAnalytics.countByStatus(observations);
        assertEquals(2, sources.size());
        assertEquals(2, sources.get(Observation.Status.VALID));
        assertEquals(3, sources.get(Observation.Status.INVALID));
    }

    @Test
    void returnsUniqueSources() {
        List<Observation> observations = List.of(
                new Observation(1, Observation.Status.VALID, "CSV", 5),
                new Observation(2, Observation.Status.INVALID, "API", 10),
                new Observation(3, Observation.Status.VALID, "CSV", 8)
        );

        Set<String> sources = ObservationAnalytics.getUniqueSources(observations);

        assertEquals(2, sources.size());
        assertEquals(List.of("CSV", "API"), new ArrayList<>(sources));
    }

    @Test
    void sortsObservations() {
        List<Observation> observations = List.of(
                new Observation(5, Observation.Status.VALID, "API", 5),
                new Observation(2, Observation.Status.INVALID, "CSV", 10),
                new Observation(4, Observation.Status.VALID, "CSV", 11),
                new Observation(3, Observation.Status.INVALID, "API", 2),
                new Observation(6, Observation.Status.INVALID, "API", 5),
                new Observation(1, Observation.Status.VALID, "CSV", 17)
        );

        List<Observation> sorted = ObservationAnalytics.sortObservations(observations);

        assertEquals(3, sorted.get(0).getId());
        assertEquals(5, sorted.get(1).getId());
        assertEquals(6, sorted.get(2).getId());
        assertEquals(2, sorted.get(3).getId());
        assertEquals(4, sorted.get(4).getId());
        assertEquals(1, sorted.get(5).getId());

        assertNotSame(observations, sorted);

        assertEquals(5, observations.get(0).getId());
        assertEquals(2, observations.get(1).getId());
        assertEquals(4, observations.get(2).getId());
    }
}
