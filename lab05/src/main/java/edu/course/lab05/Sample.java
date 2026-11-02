package edu.course.lab05;

public final class Sample {

    public enum Status {
        WAITING,
        IN_PROGRESS,
        READY
    };

    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final Status status;

    public Sample(String id,
                  String label,
                  String source,
                  int featureCount,
                  Status status) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("[ERROR] id must not be empty or null.");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("[ERROR] label must not be empty or null.");
        }
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("[ERROR] source must not be empty or null.");
        }
        if (featureCount <= 0) {
            throw new IllegalArgumentException("[ERROR] featureCount must be a positive number.");
        }
        if (status == null) {
            throw new IllegalArgumentException("[ERROR] status must not be null.");
        }

        this.id = id;
        this.label = label;
        this.featureCount = featureCount;
        this.source = source;
        this.status = status;
    }

    public String getId() { return id; }
    public String getLabel() {return label; }
    public String getSource() {return source; }
    public int getFeatureCount() {return featureCount; }
    public Status getStatus() {return status; }


}
