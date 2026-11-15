package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class SampleRegistry {
    private final Map<SampleId, DataSample> samples = new HashMap<>();

    public void put(SampleId id, DataSample sample) {
        if (id == null) {
            throw new IllegalArgumentException("[ERROR] id must not be null");
        }
        if (sample == null) {
            throw new IllegalArgumentException("[ERROR] sample must not be null");
        }

        samples.put(id, sample);
    }

    public DataSample get(SampleId id) {
        if (id == null) {
            throw new IllegalArgumentException("[ERROR] id must not be null");
        }

        return samples.get(id);
    }

    public void remove(SampleId id) {
        if (id == null) {
            throw new IllegalArgumentException("[ERROR] id must not be null");
        }

        samples.remove(id);
    }

    public boolean contains(SampleId id) {
        if (id == null) {
            throw new IllegalArgumentException("[ERROR] id must not be null");
        }

        return samples.containsKey(id);
    }

    public int size() {
        return samples.size();
    }
}
