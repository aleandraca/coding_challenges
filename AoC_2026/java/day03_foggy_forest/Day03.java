import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day03 {
  public static void main(String[] args) throws Exception {
    //testSample();
    //IO.println(part1(readInput("day03", "input.txt")[0]));
    IO.println(part2(readInput("day03", "input.txt")[0]));
  }

  public static String[] readInput(String day, String file) throws Exception {
    return Files.readString(Path.of("../../inputs/" + day + "/" + file)).split("---");
  }

  public static long part1(String map) {
    long squares = 0;
    char[][] grid = makeGrid(map);
    int maxRow = grid.length - 1;
    int maxCol = grid[0].length - 1;
    for (int r = 0; r < maxRow; r++) {
      for (int c = 0; c < maxCol; c++) {
        if (grid[r][c] != '#')
          continue;
        for (int d = 1; r + d <= maxRow && c + d <= maxCol; d++) {
          if (grid[r][c + d] == '#'
              && grid[r + d][c] == '#'
              && grid[r + d][c + d] == '#') {
            squares++;
          }
        }
      }
    }
    return squares;
  }
  
  public record Point(int r,  int c){}

  public static long part2(String map) {
    char[][] grid = makeGrid(map);
    int rows = grid.length;
    int cols = grid[0].length;

    var trees = new ArrayList<Point>();
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (grid[r][c] == '#')
          trees.add(new Point(r, c));
      }
    }

    long squares = 0L;
    for (int i = 0; i < trees.size(); i++) {
      var t1 = trees.get(i);
      for (int j = 0; j < trees.size(); j++) {
        if (i == j)
          continue;
        var t2 = trees.get(j);

        int dr = t2.r - t1.r;
        int dc = t2.c - t1.c;

        int r3 = t1.r + dc;
        int c3 = t1.c - dr;
        int r4 = t2.r + dc;
        int c4 = t2.c - dr;

        if (inBounds(r3, c3, rows, cols) && inBounds(r4, c4, rows, cols)) {
          if (grid[r3][c3] == '#' && grid[r4][c4] == '#')
            squares++;
        }
      }
    }
    return squares / 4;
  }

  private static boolean inBounds(int r, int c, int rows, int cols) {
    return r >= 0 && r < rows && c >= 0 && c < cols;
  }

  private static char[][] makeGrid(String map) {
    return map.strip().lines().map(String::toCharArray).toArray(char[][]::new);
  }

  private static void testSample() throws Exception {
    var maps = readInput("day03", "sample.txt");
    assertThat(part1(maps[0]), 1);
    assertThat(part1(maps[1]), 1);
    assertThat(part1(maps[2]), 1);
    assertThat(part1(maps[3]), 1);

    assertThat(part1(maps[4]), 2);
    assertThat(part1(maps[5]), 2);
    assertThat(part1(maps[6]), 2);
    assertThat(part1(maps[7]), 2);

    assertThat(part1(maps[8]), 5);
    assertThat(part1(maps[9]), 30);
  }

  private static void assertThat(long actual, long expected) {
    System.out.println((actual == expected ? "🟢" : "🔴")
        + " Result " + actual
        + " Expected " + expected);
  }
}