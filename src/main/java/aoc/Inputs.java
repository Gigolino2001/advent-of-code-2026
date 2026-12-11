package aoc;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Helpers for loading puzzle input from the classpath (src/main/resources/dayNN/). */
public final class Inputs {
    private Inputs() {}

    public static String read(int day, String file) {
        String path = "/day%02d/%s".formatted(day, file);
        try (InputStream in = Inputs.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException(
                        "Missing resource src/main/resources" + path + " - paste your puzzle input there.");
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).stripTrailing();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static List<String> lines(int day, String file) {
        return read(day, file).lines().toList();
    }

    public static Character[] chars(int day, String file) {
        return read(day, file)
                .chars()
                .mapToObj(c -> (char) c)
                .toArray(Character[]::new);
    }
}
