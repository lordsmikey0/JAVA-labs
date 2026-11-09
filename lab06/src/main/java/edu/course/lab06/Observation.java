package edu.course.lab06;

public class Observation {
    public enum Status {
        INVALID,
        VALID
    }

    private final int id;
    private final Status status;
    private final String source;
    private final int featureCount;

    public Observation(int id, Status status, String source, int featureCount) {
        if (id < 0) {
            throw new IllegalArgumentException("[ERROR] id can't be negative");
        }
        if (status == null) {
            throw new IllegalArgumentException("[ERROR] status must not be null");
        }
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("[ERROR] source must not be null or empty");
        }
        if (featureCount < 0) {
            throw new IllegalArgumentException("[ERROR] featureCount must be a positive number");
        }

        this.id = id;
        this.status = status;
        this.source = source;
        this.featureCount = featureCount;
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public String getSource() {
        return source;
    }

    public int getFeatureCount() {
        return featureCount;
    }

}
