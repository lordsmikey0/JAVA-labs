package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MutableKeyExperimentTest {

    @Test
    void shouldDemonstrateLookupProblemAfterKeyMutation() {
        Map<MutableSampleId, String> map = new HashMap<>();

        MutableSampleId key = new MutableSampleId("temperature", 1);

        map.put(key, "Stored value");

        assertEquals("Stored value", map.get(key));

        key.setDatasetName("pressure");

        assertNull(map.get(key));
        assertEquals(1, map.size());
    }
}