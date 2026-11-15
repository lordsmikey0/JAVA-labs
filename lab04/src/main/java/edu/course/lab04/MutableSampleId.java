package edu.course.lab04;

import java.util.Objects;

class MutableSampleId {
    private String datasetName;
    private final int observationNumber;

    MutableSampleId(String datasetName, int observationNumber) {
        this.datasetName = datasetName;
        this.observationNumber = observationNumber;
    }

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MutableSampleId)) {
            return false;
        }

        MutableSampleId other = (MutableSampleId) obj;
        return observationNumber == other.observationNumber
                && Objects.equals(datasetName, other.datasetName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetName, observationNumber);
    }
}