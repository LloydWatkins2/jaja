import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/** J05033sapxepthoigian */
public class J05033sapxepthoigian {
  public static class tg {
    int hr, min, sec;

    public tg(int hr, int min, int sec) {
      this.hr = hr;
      this.min = min;
      this.sec = sec;
    }

    @Override
    public String toString() {
      return String.format("%d %d %d", this.hr, this.min, this.sec);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<tg> ar = new ArrayList<>();
    while (t-- > 0) {
      ar.add(new tg(sc.nextInt(), sc.nextInt(), sc.nextInt()));
    }
    Collections.sort(
        ar,
        (tg a, tg b) -> {
          if (a.hr == b.hr) {
            if (a.min == b.min) {
              return a.sec - b.sec;
            }
            return a.min - b.min;
          }
          return a.hr - b.hr;
        });
    for (tg tg : ar) {
      System.out.println(tg);
    }
  }
}
