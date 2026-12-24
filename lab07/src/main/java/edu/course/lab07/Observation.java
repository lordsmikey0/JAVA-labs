package edu.course.lab07;

public class Observation {
    public enum Status {
        VALID,
        INVALID
    }

    private final String source;
    private final String label;
    private final int featureCount;
    private final Status status;

    public Observation(
            String source,
            String label,
            int featureCount,
            Status status
    ) {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("[ERROR] source can't be null or empty.");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("[ERROR] label can't be null or empty.");
        }
        if (featureCount < 0) {
            throw new IllegalArgumentException("[ERROR] featureCount must be non-negative.");
        }
        if (status == null) {
            throw new IllegalArgumentException("[ERROR] status can't be null.");
        }

        this.source = source.trim();
        this.label = label.trim();
        this.featureCount = featureCount;
        this.status = status;
    }

    public String getSource() { return source; }
    public String getLabel() { return label; }
    public int getFeatureCount() { return featureCount; }
    public Status getStatus() { return status; }

}