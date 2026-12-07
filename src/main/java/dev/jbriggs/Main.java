package dev.jbriggs;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class Main {
  static void main() throws IOException {
    String input = readInput("/input/day02.txt");
    IO.println("Day 2, Part 1: " + Day02.partOne(input));
    IO.println("Day 2, Part 2: " + Day02.partTwo(input));
  }

  private static String readInput(String resource) throws IOException {
    try (InputStream stream = Main.class.getResourceAsStream(resource)) {
      Objects.requireNonNull(stream, "Missing puzzle input: src/main/resources" + resource);
      return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
    }
  }
}
