package edu.course.lab02;;

public class DataSample {
    /**
     * Класс образцов данных.
     */
    public enum SampleStatus {
        NEW,
        PROCESSED,
        REJECTED
    }

    private final String id;
    private final String label;
    private SampleStatus status;
    private final double[] features;


    // Инициализация
    public DataSample(String id,  String label, SampleStatus status, double [] features) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("[ERROR]: id cannot be null or empty");
        }

        if (label == null || label.isEmpty()) {
            throw new IllegalArgumentException("[ERROR]: label cannot be null or empty");
        }

        if (status == null) {
            throw new IllegalArgumentException("[ERROR]: status cannot be null");
        }

        if (features == null || features.length == 0) {
            throw new IllegalArgumentException("[ERROR]: features cannot be null and must have at least 1 element");
        }

        this.id = id;
        this.label = label;
        this.status = status;
        this.features = features.clone();
    }

    // Основные методы
    public void changeStatus(SampleStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("[ERROR]: status cannot be null");
        }

        this.status = status;
    }

    public boolean isReady() {
        return status == SampleStatus.PROCESSED;
    }

    public double avgFeatures() {
        double sum = 0;

        for (double feature : features) {
            sum += feature;
        }

        return sum / features.length;
    }


    // Геттеры
    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public SampleStatus getStatus() {
        return status;
    }

    public double[] getFeatures() {
        return features.clone();
    }
}
