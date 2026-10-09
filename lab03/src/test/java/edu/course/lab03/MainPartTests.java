package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainPartTests {
    @Test
    public void featureProcessorRejectsNullStrategy() {
        assertThrows(IllegalArgumentException.class, () -> new FeatureProcessor(null));
    }

    @Test
    public void minMaxNormalizationThrowsExceptionForNullArray() {
        MinMaxNormalization strategy = new MinMaxNormalization();

        assertThrows(IllegalArgumentException.class, () -> strategy.normalize(null));
    }

    @Test
    public void minMaxNormalizationThrowsExceptionForEmptyArray() {
        MinMaxNormalization strategy = new MinMaxNormalization();

        assertThrows(IllegalArgumentException.class, () -> strategy.normalize(new double[0]));
    }
}
