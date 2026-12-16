import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/** J05049lietkexuathangtheonhom */
public class J05049lietkexuathangtheonhom {
  public static class bak {
    String mah;
    long nhap, xuat, dongia, tien, thue;

    public bak(String mah, long soluong) {
      this.mah = mah;
      this.nhap = soluong;
      char dau = this.mah.charAt(0);
      char cuoi = this.mah.charAt(this.mah.length() - 1);
      if (dau == 'A') {
        this.xuat = Math.round(this.nhap * 0.6);
      }
      if (dau == 'B') {
        this.xuat = Math.round(this.nhap * 0.7);
      }
      if (cuoi == 'Y') {
        this.dongia = 110000;
      }
      if (cuoi == 'N') this.dongia = 135000;
      this.tien = this.xuat * this.dongia;
      if (dau == 'A' && cuoi == 'Y') this.thue = Math.round(this.tien * 0.08);
      if (dau == 'A' && cuoi == 'N') this.thue = Math.round(this.tien * 0.11);
      if (dau == 'B' && cuoi == 'Y') this.thue = Math.round(this.tien * 0.17);
      if (dau == 'B' && cuoi == 'N') this.thue = Math.round(this.tien * 0.22);
    }

    @Override
    public String toString() {
      return String.format(
          "%s %d %d %d %d %d", this.mah, this.nhap, this.xuat, this.dongia, this.tien, this.thue);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<bak> hm = new ArrayList<>();
    int t = sc.nextInt();
    sc.nextLine();
    while (t-- > 0) {
      String mah = sc.nextLine();
      hm.add(new bak(mah, Long.parseLong(sc.nextLine())));
    }
    String s = sc.nextLine();
    char c = s.charAt(0);
    Collections.sort(hm, (a, b) -> Long.compare(b.thue, a.thue));
    for (bak bak : hm) {
      if (bak.mah.charAt(0) == c) {
        System.out.println(bak);
      }
    }
  }
}
