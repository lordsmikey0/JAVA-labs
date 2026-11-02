package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;

public final class SampleFileLoader {
    private static final String HEADER = "id;label;source;featureCount;status";

    public LoadResult load(Path path) {
        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("[ERROR]: Cannot read " + path, e);
        }

        List<Sample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        if (lines.isEmpty()) {
            errors.add(new ValidationError(1, "header", "File is empty"));
            return new LoadResult(samples, errors);
        }
        if (!HEADER.equals(lines.get(0))) {
            errors.add(new ValidationError(1, "header", "Wrong header"));
            return new LoadResult(samples, errors);
        }

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(";", -1);

            if (fields.length != 5) {
                errors.add(new ValidationError(
                        i + 1,
                        "columns",
                        "Expected 5 fields, got " + fields.length
                ));
                continue;
            }

            String id = fields[0];

            if (id.isBlank()) {
                errors.add(new ValidationError(
                        i + 1,
                        "id",
                        "Got an empty field"
                ));
                continue;
            }

            String label = fields[1];

            if (label.isBlank()) {
                errors.add(new ValidationError(
                        i + 1,
                        "label",
                        "Got an empty field"
                ));
                continue;
            }

            String source = fields[2];

            if (source.isBlank()) {
                errors.add(new ValidationError(
                        i + 1,
                        "source",
                        "Got an empty field"
                ));
                continue;
            }

            int featureCount;

            try {
                featureCount = Integer.parseInt(fields[3]);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        i + 1,
                        "featureCount",
                        "featureCount field is not a number"
                ));
                continue;
            }
            if (featureCount < 0) {
                errors.add(new ValidationError (
                        i + 1,
                        "featureCount",
                        "featureCount must be a positive number"
                ));
                continue;
            }

            Sample.Status status;

            try {
                status = Sample.Status.valueOf(fields[4]);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(
                        i + 1,
                        "status",
                        "Invalid status value"
                ));
                continue;
            }

            Sample sample = new Sample(
                    id,
                    label,
                    source,
                    featureCount,
                    status);

            samples.add(sample);
        }

        return new LoadResult(samples, errors);
    }
}
