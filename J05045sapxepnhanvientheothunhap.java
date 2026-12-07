import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class J05045sapxepnhanvientheothunhap {
  public static class nv {
    String mvn, ten;
    long pccv, luongchinh, tamung, conlai;

    public nv(int cnt, String ten, String chucvu, long luongcb, long songaycong) {
      this.mvn = String.format("NV%02d", cnt);
      this.ten = ten;
      this.luongchinh = luongcb * songaycong;
      if (chucvu.equals("GD")) {
        this.pccv = 500;
      } else if (chucvu.equals("PGD")) {
        this.pccv = 400;
      } else if (chucvu.equals("TP")) {
        this.pccv = 300;
      } else if (chucvu.equals("KT")) {
        this.pccv = 250;
      } else {
        this.pccv = 100;
      }
      double temp = (this.luongchinh + pccv) * 2 / 3;
      this.tamung = temp < 25000 ? (long) Math.round(temp / 1000) * 1000 : 25000;
      this.conlai = this.luongchinh - this.tamung + this.pccv;
    }

    @Override
    public String toString() {
      return String.format(
          "%s %s %d %d %d %d",
          this.mvn, this.ten, this.pccv, this.luongchinh, this.tamung, this.conlai);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<nv> ar = new ArrayList<>();
    int t = sc.nextInt();
    int cnt = 1;
    sc.nextLine();
    while (t-- > 0) {
      ar.add(
          new nv(
              cnt++,
              sc.nextLine(),
              sc.nextLine(),
              Long.parseLong(sc.nextLine()),
              Long.parseLong(sc.nextLine())));
    }
    Collections.sort(
        ar,
        (a, b) -> {
          long ta = a.luongchinh + a.pccv;
          long tb = b.luongchinh + b.pccv;
          if (ta != tb) return Long.compare(tb, ta);
          return a.mvn.compareTo(b.mvn);
        });
    for (nv nv : ar) {
      System.out.println(nv);
    }
  }
}
