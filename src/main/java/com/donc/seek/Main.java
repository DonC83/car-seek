package com.donc.seek;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class Main {

  public static void main(String[] args) throws ParseException {
    Path path = null;
    if (args.length > 0) {
      path = Paths.get(args[0]);
      if (!Files.exists(path)) {
        System.err.println("File not found: " + args[0]);
        System.exit(1);
      }
    } else {
      String file = "/input.txt";
      URL u = Main.class.getResource(file);
      try {
        assert u != null;
        path = Paths.get(u.toURI());
      } catch (URISyntaxException e) {
        System.err.println("Error getting file URI: " + e.getMessage());
        System.exit(1);
      }
    }

    Map<String, Integer> counts = new HashMap<>();
    try (Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
      lines
          .filter(line -> !line.isBlank())
          .forEach(line -> {
            String[] parts = line.split(" ");
            if (counts.computeIfPresent(parts[0], (k, v) -> v + Integer.parseInt(parts[1])) == null) {
              counts.put(parts[0], Integer.parseInt(parts[1]));
            }
          });
    } catch (Exception e) {
      System.err.println("Error reading file: " + e.getMessage());
      System.exit(1);
    }

    DataCounter dc = new DataCounter();
    Map<String, Integer> totals = dc.GetTotalsByDay(counts);
    System.out.println("Total cars seen per day:");
    totals.forEach((k, v) -> System.out.println(k + " " + v));

    totals = dc.GetTopTotals(counts, 3);
    System.out.println("Top 3 half hours with the most cars seen:");
    totals.forEach((k, v) -> System.out.println(k + " " + v));

    System.out.println("Bottom 1.5 hours with the least cars seen:");
    totals = dc.GetBottomNumbers(counts, 3);
    totals.forEach((k, v) -> System.out.println(k + " " + v));
  }


}

