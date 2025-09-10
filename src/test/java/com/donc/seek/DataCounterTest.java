package com.donc.seek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DataCounterTest {

  private DataCounter dataCounter;
  private Map<String, Integer> testCounts;

  @BeforeEach
  void setUp() {
    dataCounter = new DataCounter();
    testCounts = new HashMap<>();
    testCounts.put("2025-12-01T05:00:00", 5);
    testCounts.put("2025-12-01T05:30:00", 10);
    testCounts.put("2025-12-01T06:00:00", 1);//16
    testCounts.put("2025-12-02T12:30:00", 8);
    testCounts.put("2025-12-02T13:00:00", 7);
    testCounts.put("2025-12-02T13:30:00", 9);//24
    testCounts.put("2025-12-05T14:00:00", 22);
    testCounts.put("2025-12-05T14:30:00", 4);
    testCounts.put("2025-12-05T15:00:00", 2);//28
    testCounts.put("2025-12-18T14:00:00", 24);
    testCounts.put("2025-12-18T14:30:00", 18);
    testCounts.put("2025-12-18T15:00:00", 1);//45
  }

  @Test
  void TestGetTotalsByDay() throws ParseException {
    Map<String, Integer> totals = dataCounter.GetTotalsByDay(testCounts);
    assertNotNull(totals);
    assertEquals(16, totals.get("2025-12-01"));
    assertEquals(24, totals.get("2025-12-02"));
    assertEquals(28, totals.get("2025-12-05"));
    assertEquals(43, totals.get("2025-12-18"));
  }

  @Test
  void TestGetTop() {
    Map<String, Integer> totals = dataCounter.GetTopTotals(testCounts, 3);
    assertNotNull(totals);
    assertEquals(24, totals.get("2025-12-18T14:00:00"));
    assertEquals(22, totals.get("2025-12-05T14:00:00"));
    assertEquals(18, totals.get("2025-12-18T14:30:00"));
  }

  @Test
  void TestGetBottomNumbers() {
    Map<String, Integer> totals = dataCounter.GetBottomNumbers(testCounts,3);
    assertNotNull(totals);
    assertEquals(16, totals.get("2025-12-01T05:00:00 2025-12-01T05:30:00 2025-12-01T06:00:00"));
  }

}