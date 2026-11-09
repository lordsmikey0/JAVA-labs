package edu.course.lab06;

import java.util.*;

public class ObservationAnalytics {
    public static Map<Observation.Status, Integer> countByStatus(
            List<Observation> observations
    ) {
        Map<Observation.Status, Integer> counts = new HashMap<>();

        for (Observation observation: observations) {
            Observation.Status status = observation.getStatus();

            int count = counts.getOrDefault(status, 0);
            counts.put(status, count + 1);
        }

        return counts;
    }

    public static Set<String> getUniqueSources (
            List<Observation> observations
    ) {
        Set<String> sources = new LinkedHashSet<>();

        for (Observation observation: observations) {
            sources.add(observation.getSource());
        }

        return sources;
    }

    public static List<Observation> sortObservations(
            List<Observation> observations
    ) {
        List<Observation> sorted = new ArrayList<>(observations);

        Comparator<Observation> comparator =
                Comparator.comparingInt(Observation::getFeatureCount)
                                .thenComparingInt(Observation::getId);
        sorted.sort(comparator);

        return sorted;
    }
}
