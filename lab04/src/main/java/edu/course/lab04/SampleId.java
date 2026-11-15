package edu.course.lab04;

import java.util.Objects;

public class SampleId {
    private final String datasetName;
    private final int observationNumber;

    public SampleId(String datasetName, int observationNumber) {
        if (datasetName == null || datasetName.isBlank()) {
            throw new IllegalArgumentException("[ERROR] datasetName must not be null or empty");
        }
        if (observationNumber < 0) {
            throw new IllegalArgumentException("[ERROR] observationNumber must be a positive number or zero");
        }

        this.datasetName = datasetName.strip();
        this.observationNumber = observationNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SampleId)) {
            return false;
        }

        SampleId other = (SampleId) obj;
        return (this.datasetName.equals(other.datasetName)) && (this.observationNumber == other.observationNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetName, observationNumber);
    }

    public String getDatasetName() {
        return datasetName;
    }

    public int getObservationNumber() {
        return observationNumber;
    }
}
