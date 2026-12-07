package dev.jbriggs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WaypointProgramOptimiserTest {
  @Test
  void returnsSingleCharacter() {
    assertEquals("r", WaypointProgramOptimiser.optimise("r"));
  }

  @Test
  void returnsAllCharacters() {
    assertEquals("rvbgyo", WaypointProgramOptimiser.optimise("rvbgyo"));
  }

  @Test
  void returnsAndSortsAllCharacters() {
    assertEquals("rvbgyo", WaypointProgramOptimiser.optimise("roygbv"));
  }

  @Test
  void returnsAndSortsExample() {
    assertEquals("rrbbyy", WaypointProgramOptimiser.optimise("rybryb"));
  }

  @Test
  void returnsAndSortsExampleTwo() {
    assertEquals("rvvvbg", WaypointProgramOptimiser.optimise("vrvbvg"));
  }
}
