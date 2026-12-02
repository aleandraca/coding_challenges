import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.*;

public class Day2GiftShop {
  public static void main(String[] args) throws Exception {
    IO.println(sumInvalidIds("sample.txt"));
  }

  public static long sumInvalidIds(String file) throws Exception {
    var ranges = Files.readAllLines(Paths.get(file)).get(0).split(",");
    long invalidIdsSum = 0l;
    for (var range : ranges) {
      IO.println("range:"+ range);
      var rango = range.split("-");
      var start = Long.parseLong(rango[0]);
      var end = Long.parseLong(rango[1]);
      for (long i = start; i <= end; i++) {
        var iStr = String.valueOf(i);
        if (iStr.length() % 2 != 0)
          continue;
        var left = iStr.substring(0, iStr.length() / 2);
        var right = iStr.substring(iStr.length() / 2);
        if (left.equals(right)) {
          invalidIdsSum += i;
          IO.print("❌");
        }
        IO.println("\ti:"+ i+" left:" + left + " right:"+right);
      }
    }
    return invalidIdsSum;
  }
}
