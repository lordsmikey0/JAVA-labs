package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {
    public List<Observation> filterByStatus(
            List<Observation> observations,
            Observation.Status status
    ) {
        return observations.stream()
                .filter(x -> x.getStatus() == status)
                .toList();
    }

    public List<String> getNormalizedLabels(
            List<Observation> observations
    ) {
        return observations.stream()
                .map(x -> x.getLabel().trim().toLowerCase())
                .sorted()
                .toList();
    }

    public Map<String, Long> countBySource(
            List<Observation> observations
    ) {
        return observations.stream()
                .map(x -> x.getSource().trim().toLowerCase())
                .collect(Collectors.groupingBy(
                        x -> x,
                        Collectors.counting()
                ));
    }

    public Optional<Observation> findMaxFeatureCount(
            List<Observation> observations
    ) {
        return observations.stream()
                .max(Comparator.comparingInt(Observation::getFeatureCount));
    }

    public List<Observation> sortObservations(
            List<Observation> observations
    ) {
        return observations.stream().
                sorted(Comparator.comparingInt(
                        Observation::getFeatureCount)
                        .thenComparing(Observation::getSource))
                .toList();
    }
}
