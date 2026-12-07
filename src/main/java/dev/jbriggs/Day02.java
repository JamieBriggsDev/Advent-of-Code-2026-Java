package dev.jbriggs;

public final class Day02 {
  private Day02() {}

  public static long partOne(String program) {
    return Waypoints.computeDistance(program);
  }

  public static long partTwo(String program) {
    var optimal = WaypointProgramOptimiser.optimise(program);
    return Waypoints.computeDistance(optimal);
  }
}
