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
