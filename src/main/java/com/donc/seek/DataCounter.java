package com.donc.seek;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class DataCounter {

  private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

  public Map<String, Integer> GetTotalsByDay(Map<String, Integer> counts) throws ParseException {
    Map<String, Integer> totals = new TreeMap<>();
    for (String key : counts.keySet()) {
      Date d = DATE_FORMAT.parse(key);
      if (totals.computeIfPresent(DATE_FORMAT.format(d), (k, v) -> v + counts.get(key)) == null) {
        totals.put(DATE_FORMAT.format(d), counts.get(key));
      }
    }
    return totals;
  }

  public Map<String, Integer> GetTopTotals(Map<String, Integer> counts, int limit) {
    return counts.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(limit).collect(
        Collectors.toMap(
            Map.Entry::getKey,
            Map.Entry::getValue,
            (e1, e2) -> e1,
            LinkedHashMap::new));
  }

  public Map<String, Integer> GetBottomNumbers(Map<String, Integer> counts, int intervals) {
    Map<String, Integer> bottom = new TreeMap<>(counts);
    List<String> keys = new ArrayList<>(bottom.keySet());
    Map<String, Integer> result = new TreeMap<>();
    for (int i = 0; i < keys.size(); i += intervals) {
      StringBuilder newKey = new StringBuilder();
      int total = 0;
      for (int j = i; j < i + intervals && j < keys.size(); j++) {
        String key = keys.get(j);
        Integer value = counts.get(key);
        newKey.append(" ").append(key);
        total += value;
      }
      result.put(newKey.toString().trim(), total);
    }

    return result.entrySet().stream().sorted(Map.Entry.comparingByValue()).limit(1).collect(Collectors.toMap(
        Map.Entry::getKey,
        Map.Entry::getValue,
        (e1, e2) -> e1,
        LinkedHashMap::new));
  }

}
