import java.util.*;
import java.nio.file.*;

public class Day02 {
    public static void main(String[] args) throws Exception {
      for (var instructions : readInput("day02", "sample.txt")) {
        IO.println(part2(instructions));
        IO.println(part2v2(instructions));
      }
    }

    public static List<String> readInput(String day, String file) throws Exception {
      return Files
        .readAllLines(Path.of("../../inputs/"+day+"/"+file));
    }

    public static int part1(String instructions) {
      var colors = "roygbv".toCharArray();
      int distance = 0;
      for (char targetColor : instructions.toCharArray()) {
        do {
          distance++;
        } while (colors[distance % colors.length] != targetColor);
      }
      return distance;
    }

    public static int part1v2(String instructions) {
      var colors = "roygbv";
      int current = 0;
      int distance = 0;
      for (int i = 0; i < instructions.length(); i++) {
        int target = colors.indexOf(instructions.charAt(i));
        if (target > current) {
          distance += (target - current);
        } else {
          distance += (target + (colors.length() - current));
        }
        current = target;
      }
      return distance;
    }

    public static int part1v3(String instructions) {
      var colors = "roygbv";
      int current = 0;
      int wraps = 0;
      for (int i = 0; i < instructions.length(); i++) {
        int target = colors.indexOf(instructions.charAt(i));
        if (target <= current) {
          wraps++;
        }
        current = target;
      }
      return wraps * colors.length() + current;
    }

    public static int part2(String instructions) {
      var colors = "rvbgyo";
      var map = new HashMap<Character, Integer>();
      var rearranged = new StringBuilder();
      for (int i = 0; i < instructions.length(); i++) {
        map.merge(instructions.charAt(i), 1, Integer::sum);
      }
      for (int i = 0; i < colors.length(); i++) {
        if (map.containsKey(colors.charAt(i))) {
          int times = map.get(colors.charAt(i));
          rearranged.append(String.valueOf(colors.charAt(i)).repeat(times));
        }
      }
      return part1v3(rearranged.toString());
    }


    public static int part2v2(String instructions) {
    var colors = "oygbv";
    int lastPos = 6; // fallback if the input is all 'r's
    for (int i = 0; i < colors.length(); i++) {
        if (instructions.indexOf(colors.charAt(i)) != -1) {
            lastPos = i + 1;
            break;
        }
    }
    return (instructions.length() - 1) * 6 + lastPos;
  }
}
