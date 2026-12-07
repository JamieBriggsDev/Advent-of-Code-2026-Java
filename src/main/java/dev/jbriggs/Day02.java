package dev.jbriggs;

public final class Day02 {
  private Day02() {}

  public static long partOne(String input) {
    return Waypoints.computeDistance(firstLine(input));
  }

  public static long partTwo(String input) {
    String optimisedProgram = WaypointProgramOptimiser.optimise(firstLine(input));
    return Waypoints.computeDistance(optimisedProgram);
  }

  /** The puzzle input file ends with a newline, which is not a waypoint. */
  private static String firstLine(String input) {
    return input.lines().findFirst().orElseThrow().strip();
  }
}
