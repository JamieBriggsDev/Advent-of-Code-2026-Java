package dev.jbriggs;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class WaypointsTest {

  // roygbv ro
  @CsvSource({
      ",0",
      "o,1",
      "y,2",
      "oy,2",
      "r,6",
      "yo,7",
  })
  @ParameterizedTest
  void shouldReturnExpectedResult(String program, int expectedDistance){
    var result = Waypoints.computeDistance(program);
    assertEquals(expectedDistance, result);
  }

  @CsvSource({
      "rrvvbbggyyoo,roygbvroygbv",
      "rrrrvvvv,rvrvrvrv",
  })
  @ParameterizedTest
  void provePoint(String longer, String shorter){
    var shorterAns = Waypoints.computeDistance(shorter);
    var longerAns = Waypoints.computeDistance(longer);
    assertTrue(longerAns > shorterAns);
  }
}