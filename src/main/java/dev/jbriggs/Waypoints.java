package dev.jbriggs;

public final class Waypoints {

  private static final String WAYPOINT_PATTERN = "roygbv";

  public static int computeDistance(String program) {
    if(program == null){
      return 0;
    }

    int distance = 0;
    int positionIndex = 0;
    for(char command : program.toCharArray()){
      int target =WAYPOINT_PATTERN.indexOf(command);
      int offset = target - positionIndex;
      distance += offset <= 0 ? offset + 6 : offset;
      positionIndex = target;
    }
    return distance;
  }
}
