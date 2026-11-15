package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainPartTests {
    @Test
    void sampleRegistryShouldFindValueUsingEqualKey() {
        SampleRegistry registry = new SampleRegistry();

        SampleId firstKey = new SampleId("temperature", 1);
        SampleId secondKey = new SampleId("temperature", 1);

        DataSample sample = new DataSample(
                "sample-1", "Temperature",
                DataSample.SampleStatus.NEW,
                new double[]{10.0, 20.0}
        );

        registry.put(firstKey, sample);

        assertNotSame(firstKey, secondKey);
        assertEquals(sample, registry.get(secondKey));
    }

    @Test
    void sampleRegistryShouldReplaceValueForEqualKeyWithoutIncreasingSize() {
        SampleRegistry registry = new SampleRegistry();

        SampleId firstKey = new SampleId("temperature", 1);
        SampleId secondKey = new SampleId("temperature", 1);

        DataSample firstSample = new DataSample(
                "sample-1", "First",
                DataSample.SampleStatus.NEW,
                new double[]{10.0}
        );

        DataSample secondSample = new DataSample(
                "sample-2", "Second",
                DataSample.SampleStatus.NEW,
                new double[]{20.0}
        );

        registry.put(firstKey, firstSample);
        registry.put(secondKey, secondSample);

        assertEquals(1, registry.size());
        assertSame(secondSample, registry.get(firstKey));
    }

    @Test
    void sampleRegistryShouldKeepDifferentKeysWithSameHashCode() {
        SampleRegistry registry = new SampleRegistry();

        SampleId firstKey = new SampleId("Aa", 1);
        SampleId secondKey = new SampleId("BB", 1);

        DataSample firstSample = new DataSample(
                "sample-1", "First",
                DataSample.SampleStatus.NEW,
                new double[]{10.0}
        );

        DataSample secondSample = new DataSample(
                "sample-2", "Second",
                DataSample.SampleStatus.NEW,
                new double[]{20.0}
        );

        assertNotEquals(firstKey, secondKey);
        assertEquals(firstKey.hashCode(), secondKey.hashCode());

        registry.put(firstKey, firstSample);
        registry.put(secondKey, secondSample);

        assertEquals(2, registry.size());
        assertSame(firstSample, registry.get(firstKey));
        assertSame(secondSample, registry.get(secondKey));
    }

    @Test
    void sampleRegistryShouldReturnFalseWhenComparedWithNullOrDifferentType() {
        SampleId id = new SampleId("temperature", 1);

        assertFalse(id.equals(null));
        assertFalse(id.equals("temperature"));
    }

    @Test
    void sampleRegistryShouldSupportBasicRegistryOperations() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("temperature", 1);

        DataSample sample = new DataSample(
                "sample-1", "Temperature",
                DataSample.SampleStatus.NEW,
                new double[]{10.0}
        );

        assertEquals(0, registry.size());
        assertFalse(registry.contains(id));
        assertNull(registry.get(id));

        registry.put(id, sample);

        assertEquals(1, registry.size());
        assertTrue(registry.contains(id));
        assertSame(sample, registry.get(id));

        registry.remove(id);

        assertEquals(0, registry.size());
        assertFalse(registry.contains(id));
        assertNull(registry.get(id));
    }


    @Test
    void sampleRegistryShouldRejectNullIdWhenPutting() {
        SampleRegistry registry = new SampleRegistry();
        DataSample sample = new DataSample(
                "sample-1",
                "Temperature sample",
                DataSample.SampleStatus.NEW,
                new double[]{10.0, 20.0}
        );

        assertThrows(IllegalArgumentException.class, () -> registry.put(null, sample));
    }

    @Test
    void sampleRegistryShouldRejectNullSampleWhenPutting() {
        SampleRegistry registry = new SampleRegistry();
        SampleId id = new SampleId("temperature", 1);

        assertThrows(IllegalArgumentException.class, () -> registry.put(id, null));
    }

    @Test
    void sampleRegistryShouldRejectNullIdWhenGetting() {
        SampleRegistry registry = new SampleRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.get(null));
    }

    @Test
    void sampleRegistryShouldRejectNullIdWhenRemoving() {
        SampleRegistry registry = new SampleRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.remove(null));
    }

    @Test
    void sampleRegistryShouldRejectNullIdWhenCheckingPresence() {
        SampleRegistry registry = new SampleRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.contains(null));
    }

    @Test
    void sampleIdShouldRejectNullDatasetName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SampleId(null, 1)
        );
    }

    @Test
    void sampleIdShouldRejectEmptyDatasetName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SampleId("", 1)
        );
    }

    @Test
    void sampleIdShouldRejectBlankDatasetName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SampleId("   ", 1)
        );
    }

    @Test
    void sampleIdShouldRejectNegativeObservationNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new SampleId("temperature", -1)
        );
    }

    @Test
    void sampleIdShouldAllowZeroObservationNumber() {
        SampleId id = new SampleId("temperature", 0);

        assertEquals(0, id.getObservationNumber());
    }

    @Test
    void sampleIdShouldStripDatasetName() {
        SampleId id = new SampleId("  temperature  ", 1);

        assertEquals("temperature", id.getDatasetName());
    }

    @Test
    void sampleIdShouldReturnTrueForEqualIds() {
        SampleId first = new SampleId("temperature", 1);
        SampleId second = new SampleId("temperature", 1);

        assertEquals(first, second);
    }

    @Test
    void sampleIdShouldReturnFalseForDifferentDatasetNames() {
        SampleId first = new SampleId("temperature", 1);
        SampleId second = new SampleId("pressure", 1);

        assertNotEquals(first, second);
    }

    @Test
    void sampleIdShouldReturnFalseForDifferentObservationNumbers() {
        SampleId first = new SampleId("temperature", 1);
        SampleId second = new SampleId("temperature", 2);

        assertNotEquals(first, second);
    }

    @Test
    void sampleIdShouldReturnTrueForSameObject() {
        SampleId id = new SampleId("temperature", 1);

        assertEquals(id, id);
    }

    @Test
    void sampleIdShouldReturnFalseWhenComparedWithNull() {
        SampleId id = new SampleId("temperature", 1);

        assertNotEquals(null, id);
    }

    @Test
    void sampleIdShouldReturnFalseWhenComparedWithDifferentType() {
        SampleId id = new SampleId("temperature", 1);

        assertNotEquals("temperature", id);
    }

    @Test
    void sampleIdShouldHaveSameHashCodeForEqualIds() {
        SampleId first = new SampleId("temperature", 1);
        SampleId second = new SampleId("temperature", 1);

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void sampleIdShouldNormalizeDatasetNameForEquality() {
        SampleId first = new SampleId("  temperature  ", 1);
        SampleId second = new SampleId("temperature", 1);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

        @Test
        void dataSampleShouldRejectNullId() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            null, "Temperature",
                            DataSample.SampleStatus.NEW,
                            new double[]{10.0}
                    )
            );
        }

        @Test
        void dataSampleShouldRejectEmptyId() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "", "Temperature",
                            DataSample.SampleStatus.NEW,
                            new double[]{10.0}
                    )
            );
        }

        @Test
        void dataSampleShouldRejectNullLabel() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "sample-1", null,
                            DataSample.SampleStatus.NEW,
                            new double[]{10.0}
                    )
            );
        }

        @Test
        void dataSampleShouldRejectEmptyLabel() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "sample-1", "",
                            DataSample.SampleStatus.NEW,
                            new double[]{10.0}
                    )
            );
        }

        @Test
        void dataSampleShouldRejectNullStatus() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "sample-1", "Temperature",
                            null,
                            new double[]{10.0}
                    )
            );
        }

        @Test
        void dataSampleShouldRejectNullFeatures() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "sample-1", "Temperature",
                            DataSample.SampleStatus.NEW,
                            null
                    )
            );
        }

        @Test
        void dataSampleShouldRejectEmptyFeatures() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new DataSample(
                            "sample-1", "Temperature",
                            DataSample.SampleStatus.NEW,
                            new double[]{}
                    )
            );
        }

        @Test
        void dataSampleShouldChangeStatus() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{10.0}
            );

            sample.changeStatus(DataSample.SampleStatus.PROCESSED);

            assertEquals(DataSample.SampleStatus.PROCESSED, sample.getStatus());
        }

        @Test
        void dataSampleShouldRejectNullStatusWhenChangingStatus() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{10.0}
            );

            assertThrows(
                    IllegalArgumentException.class,
                    () -> sample.changeStatus(null)
            );
        }

        @Test
        void dataSampleShouldBeReadyOnlyWhenProcessed() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{10.0}
            );

            assertFalse(sample.isReady());

            sample.changeStatus(DataSample.SampleStatus.PROCESSED);
            assertTrue(sample.isReady());

            sample.changeStatus(DataSample.SampleStatus.REJECTED);
            assertFalse(sample.isReady());
        }

        @Test
        void dataSampleShouldCalculateAverageOfFeatures() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{10.0, 20.0, 30.0}
            );

            assertEquals(20.0, sample.avgFeatures(), 0.0001);
        }

        @Test
        void dataSampleShouldCalculateAverageForSingleFeature() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{42.5}
            );

            assertEquals(42.5, sample.avgFeatures(), 0.0001);
        }

        @Test
        void dataSampleShouldProtectFeaturesFromChangesToOriginalArray() {
            double[] features = {10.0, 20.0};

            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    features
            );

            features[0] = 999.0;

            assertEquals(15.0, sample.avgFeatures(), 0.0001);
        }

        @Test
        void dataSampleShouldReturnCopyOfFeatures() {
            DataSample sample = new DataSample(
                    "sample-1", "Temperature",
                    DataSample.SampleStatus.NEW,
                    new double[]{10.0, 20.0}
            );

            double[] returnedFeatures = sample.getFeatures();
            returnedFeatures[0] = 999.0;

            assertArrayEquals(
                    new double[]{10.0, 20.0},
                    sample.getFeatures()
            );
        }
}
