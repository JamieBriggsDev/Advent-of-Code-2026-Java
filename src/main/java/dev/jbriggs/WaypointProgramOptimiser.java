package dev.jbriggs;

import java.util.HashMap;
import java.util.Map;

public final class WaypointProgramOptimiser {
  // 'r' first as the robot starts there, then backwards around the pattern
  private static final String OPTIMAL_ORDER = "rvbgyo";

  private WaypointProgramOptimiser() {}

  public static String optimise(String input) {
    Map<Character, Integer> counts = new HashMap<>();
    for (char command : input.toCharArray()) {
      counts.merge(command, 1, Integer::sum);
    }

    // Build result
    StringBuilder result = new StringBuilder();
    for (char command : OPTIMAL_ORDER.toCharArray()) {
      result.append(String.valueOf(command).repeat(counts.getOrDefault(command, 0)));
    }
    return result.toString();
  }
}
