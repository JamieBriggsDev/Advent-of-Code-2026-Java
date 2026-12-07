package dev.jbriggs;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Day02Test {
  @Test
  void partOneExample() {
    assertEquals(16, Day02.partOne("obbvb"));
    assertEquals(30, Day02.partOne("vbgyor"));
    assertEquals(35, Day02.partOne("vvvvvv"));
  }

  @Test
  void partTwoExample() {
    assertEquals(33, Day02.partTwo("vrvbvg"));
    assertEquals(103, Day02.partTwo("roygbvroygbvroygbv"));
  }
}
