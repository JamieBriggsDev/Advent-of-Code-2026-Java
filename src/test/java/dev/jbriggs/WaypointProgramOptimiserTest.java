package dev.jbriggs;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class WaypointProgramOptimiserTest {

  @CsvSource({
      "r,r",
      "rvbgyo,rvbgyo",
      "roygbv,rvbgyo",
      "rybryb,rrbbyy",
      "roygbvroygbvrr,rrrrvvbbggyyoo",
  })
  @ParameterizedTest
  void shouldReturnExpectedResult(String program, String expected){
    var result = WaypointProgramOptimiser.optimise(program);
    assertEquals(expected, result);
  }
}