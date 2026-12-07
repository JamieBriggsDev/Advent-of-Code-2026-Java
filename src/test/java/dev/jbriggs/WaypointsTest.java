package dev.jbriggs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WaypointsTest {
  @Test
  void returnsDistanceOfOne() {
    assertEquals(1, Waypoints.computeDistance("o"));
  }

  @Test
  void returnsDistanceOfTwo() {
    assertEquals(2, Waypoints.computeDistance("oy"));
  }

  @Test
  void returnsDistanceOfThree() {
    assertEquals(3, Waypoints.computeDistance("oyg"));
  }

  @Test
  void returnsDistanceOfFour() {
    assertEquals(4, Waypoints.computeDistance("oygb"));
  }

  @Test
  void returnsDistanceOfFive() {
    assertEquals(5, Waypoints.computeDistance("oygbv"));
  }

  @Test
  void returns11FromExample() {
    assertEquals(11, Waypoints.computeDistance("roygbv"));
  }

  @Test
  void returns30FromExample() {
    assertEquals(30, Waypoints.computeDistance("vbgyor"));
  }

  @Test
  void returns35FromExample() {
    assertEquals(35, Waypoints.computeDistance("vvvvvv"));
  }

  // Order the program to get the largest distance possible.
  // Finding: ordering the program by ROYGBV is not optimal:
  // - Repeating the colour the robot is already on is the longest move, so start with R.
  // - The longest move from R to another colour is to V, not O.
  // - So order backwards from R (R,V,B,G,Y,O), making the robot go almost all the way round for
  //   each new colour.
  @Test
  void confirmReorderSuspicions() {
    // Checking example reorder
    assertLonger("rrbbyy", "rybryb");
    // Checking one of each
    assertLonger("rvbgyo", "vbgyor");
    // Checking two of each
    assertLonger("rrvvbbggyyoo", "vbgyorgbvorg");
  }

  private static void assertLonger(String longer, String shorter) {
    assertTrue(
        Waypoints.computeDistance(longer) > Waypoints.computeDistance(shorter),
        () -> longer + " should cover more distance than " + shorter);
  }
}
