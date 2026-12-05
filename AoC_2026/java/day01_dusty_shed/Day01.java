import java.util.*;
import java.nio.file.*;
import java.io.*;

public class Day01 {
  public static void main(String[] args) throws Exception {
    IO.println(part1(readInput(args[0])));
    IO.println(part2(readInput(args[0])));
  }

  public static List<Integer> readInput(String path) throws IOException {
    return Files.readAllLines(Paths.get(path)).stream()
        .map(Integer::parseInt)
        .toList();
  }

  public static long part1(List<Integer> ids) {
    var freqs = new HashMap<Integer, Integer>();
    for (int id : ids) {
      freqs.merge(id, 1, Integer::sum);
    }
    var pq = new PriorityQueue<Integer>(
      Comparator.comparingInt(freqs::get));
    for (int id : freqs.keySet()) {
      pq.offer(id);
      if (pq.size() > 3) {
        pq.poll();
      }
    }
    long product = 1L;
    for (int id : pq) {
      product *= id;
    }
    return product;
  }

  public static long part2(List<Integer> ids) {
    var freqs = new HashMap<Integer, Integer>();
    for (int id : ids) {
      freqs.merge(id, 1, Integer::sum);
    }
    var pq = new PriorityQueue<Integer>(
      Comparator.comparingInt(freqs::get).reversed());
    for (int id : freqs.keySet()) {
      pq.offer(id);
      if (pq.size() > 3) {
        pq.poll();
      }
    }
    long product = 1L;
    for (int id : pq) {
      product *= id;
    }
    return product;
  }
}
