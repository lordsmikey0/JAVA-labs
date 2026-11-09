package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ObservationTests {
    @Test
    void throwsExceptionForNegativeId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Observation (
                        -1,
                        Observation.Status.VALID,
                        "camera",
                        64
                ));
    }

    @Test
    void throwsExceptionForNullStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new Observation (
                        1,
                        null,
                        "camera",
                        64
                ));
    }

    @Test
    void throwsExceptionForNullSource() {
        assertThrows(IllegalArgumentException.class,
                () -> new Observation (
                        1,
                        Observation.Status.VALID,
                        null,
                        64
                ));
    }

    @Test
    void throwsExceptionForEmptySource() {
        assertThrows(IllegalArgumentException.class,
                () -> new Observation (
                        1,
                        Observation.Status.VALID,
                        "",
                        64
                ));

    }

    @Test
    void throwsExceptionForNegativeFeatureCount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Observation (
                        1,
                        Observation.Status.VALID,
                        "camera",
                        -1
                ));

    }
}
