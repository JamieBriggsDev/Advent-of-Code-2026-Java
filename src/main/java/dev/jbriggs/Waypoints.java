package dev.jbriggs;

public final class Waypoints {
  private static final String WAYPOINT_PATTERN = "roygbv";

  private Waypoints() {}

  public static long computeDistance(String program) {
    long distanceCovered = 0;
    int robotPosition = 0; // Always start at beginning

    // Loop through commands in program
    for (char command : program.toCharArray()) {
      // Move forward until the next waypoint of that colour. It will always be found, because the
      // pattern of waypoints repeats forever.
      do {
        robotPosition = (robotPosition + 1) % WAYPOINT_PATTERN.length();
        distanceCovered++;
      } while (WAYPOINT_PATTERN.charAt(robotPosition) != command);
    }
    return distanceCovered;
  }
}
