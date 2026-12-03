import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class J05041sapxepbangtinhluong {
  public static class bk {
    String mbk, ten;
    long luongthang, chucvu, thuclinh;
    long thuong;

    public bk(int cnt, String ten, long luongngay, long ngaycong, String chucvu) {
      this.mbk = String.format("NV%02d", cnt);
      this.ten = ten;
      this.luongthang = ngaycong * luongngay;
      if (ngaycong < 22) {
        this.thuong = 0;
      } else if (ngaycong < 25) {
        this.thuong = Math.round(this.luongthang * 0.1);
      } else {
        this.thuong = Math.round(this.luongthang * 0.2);
      }
      if (chucvu.equals("GD")) {
        this.chucvu = 250000;
      } else if (chucvu.equals("PGD")) {
        this.chucvu = 200000;
      } else if (chucvu.equals("TP")) {
        this.chucvu = 180000;
      } else {
        this.chucvu = 150000;
      }
      this.thuclinh = this.luongthang + this.thuong + this.chucvu;
    }

    @Override
    public String toString() {
      return String.format(
          "%s %s %d %d %d %d",
          this.mbk, this.ten, this.luongthang, this.thuong, this.chucvu, this.thuclinh);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    int cnt = 1;
    ArrayList<bk> ar = new ArrayList<>();
    while (t-- > 0) {
      String ten = sc.nextLine();
      String luongngay = sc.nextLine();
      String ngaycong = sc.nextLine();
      String chucvu = sc.nextLine();
      ar.add(new bk(cnt++, ten, Long.parseLong(luongngay), Long.parseLong(ngaycong), chucvu));
    }
    Collections.sort(ar, (bk a, bk b) -> Long.compare(b.thuclinh, a.thuclinh));
    long tong = 0;
    for (bk bk : ar) {
      System.out.println(bk);
      tong += bk.thuclinh;
    }
  }
}
