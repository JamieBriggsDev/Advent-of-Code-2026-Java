package dev.jbriggs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Day02Test {
  @Test
  void partOneExample() {
    assertEquals(16, Day02.partOne("obbvb"));
  }

  @Test
  void partTwoExample() {
    assertEquals(32, Day02.partTwo("rybryb"));
  }
}
