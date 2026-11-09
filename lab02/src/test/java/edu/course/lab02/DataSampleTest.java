package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataSampleTest {

    @Test
    void shouldCreateDataSample() {
        double[] features = {1.0, 2.0, 4.0};

        DataSample sample = new DataSample(
                "id-1",
                "test",
                DataSample.SampleStatus.NEW,
                features
        );

        assertEquals("id-1", sample.getId());
        assertEquals("test", sample.getLabel());
        assertEquals(DataSample.SampleStatus.NEW, sample.getStatus());
        assertArrayEquals(features, sample.getFeatures());
    }

    @Test
    void shouldChangeStatus() {
        double[] features = {1.0, 2.0, 3.0};

        DataSample sample = new DataSample(
          "id-2",
          "test",
          DataSample.SampleStatus.NEW,
                features
        );

        sample.changeStatus(DataSample.SampleStatus.REJECTED);
        assertEquals(DataSample.SampleStatus.REJECTED, sample.getStatus());
    }

    @Test
    void shouldBeReadyWhenProcessed() {
        double[] features = {5.0, 2.0, 7.0};

        DataSample sample = new DataSample(
                "id-3",
                "test",
                DataSample.SampleStatus.PROCESSED,
                features
        );

        assertTrue(sample.isReady());
    }

    @Test
    void shouldCalculateAvgFeatures() {
        double[] features = {10.0, 2.0, 6.0};

        DataSample sample = new DataSample(
                "id-4",
                "test",
                DataSample.SampleStatus.PROCESSED,
                features
        );

        assertEquals(6.0, sample.avgFeatures());
    }

    @Test
    void shouldRejectEmptyId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        "",
                        "test",
                        DataSample.SampleStatus.NEW,
                        new double[]{1.0}
                )
        );
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        null,
                        "test",
                        DataSample.SampleStatus.NEW,
                        new double[]{1.0}
                )
        );
    }

    @Test
    void shouldRejectEmptyLabel() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        "id-1",
                        "",
                        DataSample.SampleStatus.NEW,
                        new double[]{1.0}
                )
        );
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        "id-1",
                        "test",
                        null,
                        new double[]{1.0}
                )
        );
    }

    @Test
    void shouldRejectEmptyFeatures() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        "id-1",
                        "test",
                        DataSample.SampleStatus.NEW,
                        new double[]{}
                )
        );
    }

    @Test
    void shouldRejectNullFeatures() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DataSample(
                        "id-1",
                        "test",
                        DataSample.SampleStatus.NEW,
                        null
                )
        );
    }

    @Test
    void shouldCopyFeaturesInConstructor() {
        double[] features = {1.0, 2.0, 3.0};

        DataSample sample = new DataSample(
                "id-1",
                "test",
                DataSample.SampleStatus.NEW,
                features
        );

        features[0] = 999.0;

        assertArrayEquals(
                new double[]{1.0, 2.0, 3.0},
                sample.getFeatures()
        );
    }

    @Test
    void shouldReturnCopyOfFeatures() {
        DataSample sample = new DataSample(
                "id-1",
                "test",
                DataSample.SampleStatus.NEW,
                new double[]{1.0, 2.0, 3.0}
        );

        double[] features = sample.getFeatures();
        features[0] = 999.0;

        assertArrayEquals(
                new double[]{1.0, 2.0, 3.0},
                sample.getFeatures()
        );
    }
}
