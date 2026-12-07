package dev.jbriggs;

public final class WaypointProgramOptimiser {

  private final static String OPTIMAL = "rvbgyo";
  public static String optimise(String input) {

    StringBuilder sb = new StringBuilder();
    for(char colour : OPTIMAL.toCharArray()){
      for(char command : input.toCharArray()){
        if(colour == command){
          sb.append(colour);
        }
      }
    }
    return sb.toString();
  }
}
