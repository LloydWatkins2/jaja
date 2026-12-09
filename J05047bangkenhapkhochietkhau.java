import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

/** J05047bangkenhapkhochietkhau */
public class J05047bangkenhapkhochietkhau {
  public static class bk {
    String mah, ten;
    long tienchietkhau, thanhtien;

    public bk(String mah, String ten, long soluong, long dongia) {
      this.mah = mah;
      this.ten = ten;
      long temp = soluong * dongia;
      if (soluong < 5) {
        this.tienchietkhau = 0;
      } else if (soluong < 8) {
        this.tienchietkhau = (long) (temp * 0.01);
      } else if (soluong < 11) {

        this.tienchietkhau = (long) (temp * 0.02);
      } else {

        this.tienchietkhau = (long) (temp * 0.05);
      }
      this.thanhtien = temp - this.tienchietkhau;
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d", this.mah, this.ten, this.tienchietkhau, this.thanhtien);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    ArrayList<bk> ar = new ArrayList<>();
    HashMap<String, Integer> hm = new HashMap<>();
    while (t-- > 0) {
      String ten = sc.nextLine();
      String[] pr = ten.split("\\s+");
      String ans = "";
      for (int i = 0; i < 2; i++) {
        ans += Character.toUpperCase(pr[i].charAt(0));
      }
      if (hm.containsKey(ans)) {
        hm.put(ans, hm.get(ans) + 1);
      } else {
        hm.put(ans, 1);
      }
      ar.add(
          new bk(
              String.format("%s%02d", ans, hm.get(ans)),
              ten,
              Long.parseLong(sc.nextLine()),
              Long.parseLong(sc.nextLine())));
    }
    Collections.sort(ar, (a, b) -> Long.compare(b.tienchietkhau, a.tienchietkhau));
    for (bk bk : ar) {
      System.out.println(bk);
    }
  }
}
