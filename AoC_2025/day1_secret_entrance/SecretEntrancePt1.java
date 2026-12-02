import java.nio.file.Files;
import java.nio.file.Paths;

public class SecretEntrancePt1 {
  public static void main(String[] args) throws Exception {
    IO.println(countZeroClicks(args[0]));
  }
 
  public static long getPass(String file) throws Exception {
    int start = 50;
    int zeroes = 0;
    for (var line : Files.readAllLines(Paths.get(file))) {
      int clicks = Integer.parseInt(line.substring(1));
      if (line.charAt(0) == 'L') {
        start = (start - clicks) % 100;
      } else {
        start = (start + clicks) % 100;
      }
      if (start == 0) {
        zeroes++;
      }
    }
    return zeroes;
  }

  public static long countZeroClicks(String file) throws Exception {
    int start = 50;
    long zeroes = 0;
    int limit = 100;
    for (var line : Files.readAllLines(Paths.get(file))) {
      int clicks = Integer.parseInt(line.substring(1));
      IO.println("ins:" +line+" clicks: "+clicks+" start: " + start + " zeroes: " + zeroes);
      if (line.charAt(0) == 'L') {
        int distToZero = (start == 0) ? limit : start;
        if (clicks>= distToZero) {
         zeroes += 1 + (clicks - distToZero) / limit;
        }
        start = Math.floorMod(start - clicks, limit);
      } else {
        zeroes+=(start + clicks) / limit;
        start = (start + clicks) % limit;
      }
    }
    return zeroes;
  }
}
