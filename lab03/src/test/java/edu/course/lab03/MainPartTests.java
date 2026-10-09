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

    @Test
    public void meanCenteringNormalizationThrowsExceptionForNullArray() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();

        assertThrows(IllegalArgumentException.class, () -> strategy.normalize(null));
    }

    @Test
    public void meanCenteringNormalizationThrowsExceptionForEmptyArray() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();

        assertThrows(IllegalArgumentException.class, () -> strategy.normalize(new double[0]));
    }

    @Test
    public void meanCenteringNormalizationNormalizesValues() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();
        double[] values = {10, 20, 30, 40};

        assertArrayEquals(new double[] {-15, -5, 5, 15}, strategy.normalize(values), 0.0001);
    }

    @Test
    public void meanCenteringNormalizationCentersSingleValueToZero() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();
        double[] values = {42};

        assertArrayEquals(new double[] {0}, strategy.normalize(values), 0.0001);
    }

    @Test
    public void minMaxNormalizationNormalizesValues() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] values = {10, 20, 30, 40, 50};

        assertArrayEquals(new double[] {0, 0.25, 0.5, 0.75, 1}, strategy.normalize(values), 0.0001);
    }

    @Test
    public void minMaxNormalizationReturnsZeroForSingleValue() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] values = {42};

        assertArrayEquals(new double[] {0}, strategy.normalize(values), 0.0001);
    }

    @Test
    public void minMaxNormalizationReturnsMultipleZeroForIdenticalValues() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] values = {42, 42, 42};

        assertArrayEquals(new double[] {0, 0, 0}, strategy.normalize(values), 0.0001);
    }

    @Test
    public void minMaxNormalizationNormalizeNegativeValues() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] values = {-10, 0, 10};

        assertArrayEquals(new double[] {0, 0.5, 1}, strategy.normalize(values));
    }

    @Test
    public void featureProcessorProcessesValuesUsingMinMaxNormalization() {
        FeatureProcessor processor = new FeatureProcessor(new MinMaxNormalization());

        assertArrayEquals(new double[] {0, 0.5, 1}, processor.process(new double[] {10, 20, 30}), 0.0001);
    }

    @Test
    public void featureProcessorProcessesValuesUsingMeanCenteringNormalization() {
        FeatureProcessor processor = new FeatureProcessor(new MeanCenteringNormalization());

        assertArrayEquals(new double[] {-10, 0, 10}, processor.process(new double[] {10, 20, 30}), 0.0001);
    }
}
