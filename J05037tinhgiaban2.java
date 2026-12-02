import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/** J05036tinhgiaban1 */
public class J05037tinhgiaban2 {
  public static class dh {
    String mdh, name, dvi;
    long phivanchuyen, thanhtien, giaban;

    public dh(int mdh, String name, String dvi, long phivanchuyen, long thanhtien, long giaban) {
      this.mdh = String.format("MH%02d", mdh);
      this.name = name;
      this.dvi = dvi;
      this.phivanchuyen = phivanchuyen;
      this.thanhtien = thanhtien;
      this.giaban = giaban;
    }

    @Override
    public String toString() {
      return String.format(
          "%s %s %s %d %d %d",
          this.mdh, this.name, this.dvi, this.phivanchuyen, this.thanhtien, this.giaban);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    int cnt = 1;
    ArrayList<dh> ar = new ArrayList<>();
    while (t-- > 0) {
      sc.nextLine();
      String name = sc.nextLine();
      String dvi = sc.nextLine();
      long nhap = sc.nextLong();
      long soluong = sc.nextLong();
      long phivanchuyen = Math.round((nhap * soluong) * 0.05);
      long thanhtien = Math.round(phivanchuyen + (nhap * soluong));
      long giaban = (long) Math.ceil((double) (thanhtien * 1.02) / soluong);
      if (giaban % 100 != 0) giaban = giaban - giaban % 100 + 100;
      ar.add(new dh(cnt++, name, dvi, phivanchuyen, thanhtien, giaban));
    }
    Collections.sort(
        ar,
        (dh a, dh b) -> {
          return Long.compare(b.giaban, a.giaban);
        });

    for (dh dh : ar) {
      System.out.println(dh);
    }
  }
}
