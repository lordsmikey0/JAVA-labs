package edu.course.lab07;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObservationTests {

    @Test
    void rejectsNullSource() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation(null, "test", 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsEmptySource() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("", "test", 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsBlankSource() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("   ", "test", 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsNullLabel() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", null, 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsEmptyLabel() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", "", 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsBlankLabel() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", "   ", 10, Observation.Status.VALID)
        );
    }

    @Test
    void rejectsNegativeFeatureCount() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", "test", -1, Observation.Status.VALID)
        );

        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", "test", Integer.MIN_VALUE, Observation.Status.VALID)
        );
    }

    @Test
    void acceptsZeroFeatureCount() {
        Observation observation = new Observation(
                "camera", "test", 0, Observation.Status.VALID
        );

        assertEquals(0, observation.getFeatureCount());
    }

    @Test
    void acceptsMaximumFeatureCount() {
        Observation observation = new Observation(
                "camera", "test", Integer.MAX_VALUE, Observation.Status.VALID
        );

        assertEquals(Integer.MAX_VALUE, observation.getFeatureCount());
    }

    @Test
    void rejectsNullStatus() {
        assertThrows(IllegalArgumentException.class, () ->
                new Observation("camera", "test", 10, null)
        );
    }

    @Test
    void acceptsBothStatuses() {
        Observation valid = new Observation(
                "camera", "test1", 10, Observation.Status.VALID
        );

        Observation invalid = new Observation(
                "camera", "test2", 10, Observation.Status.INVALID
        );

        assertEquals(Observation.Status.VALID, valid.getStatus());
        assertEquals(Observation.Status.INVALID, invalid.getStatus());
    }

    @Test
    void preservesConstructorValues() {
        Observation observation = new Observation(
                "camera", "test", 64, Observation.Status.VALID
        );

        assertAll(
                () -> assertEquals("camera", observation.getSource()),
                () -> assertEquals("test", observation.getLabel()),
                () -> assertEquals(64, observation.getFeatureCount()),
                () -> assertEquals(Observation.Status.VALID, observation.getStatus())
        );
    }

    @Test
    void trimsSourceAndLabel() {
        Observation observation = new Observation(
                "  camera  ",
                "  test01  ",
                64,
                Observation.Status.VALID
        );

        assertEquals("camera", observation.getSource());
        assertEquals("test01", observation.getLabel());
    }
}