import java.util.ArrayList;
import java.util.Scanner;

public class J05044lietkenhanvientheochucvu {
  public static class NV {
    String mnv, name, chucvu;
    long phucap, luongchinh, tamung, conlai;

    public NV(int cnt, String name, String chucvu, long luongcb, long songaycong) {
      this.mnv = String.format("NV%02d", cnt);
      this.name = name;
      this.chucvu = chucvu;
      if (chucvu.equals("GD")) {
        this.phucap = 500;
      } else if (chucvu.equals("PGD")) {

        this.phucap = 400;
      } else if (chucvu.equals("TP")) {

        this.phucap = 300;
      } else if (chucvu.equals("KT")) {
        this.phucap = 250;
      } else {

        this.phucap = 100;
      }

      this.luongchinh = luongcb * songaycong;
      double temp = (this.luongchinh) * 2 / 3;

      if (temp < 25000) {
        this.tamung = temp % 1000 == 0 ? Math.round(temp) : Math.round((temp / 1000)) * 1000;
      } else {
        this.tamung = 25000;
      }
      this.conlai = this.luongchinh - this.tamung + this.phucap;
    }

    @Override
    public String toString() {
      return String.format(
          "%s %s %d %d %d %d",
          this.mnv, this.name, this.phucap, this.luongchinh, this.tamung, this.conlai);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    int cnt = 1;

    sc.nextLine();
    ArrayList<NV> ar = new ArrayList<>();
    while (t-- > 0) {
      ar.add(
          new NV(
              cnt++,
              sc.nextLine(),
              sc.nextLine(),
              Long.parseLong(sc.nextLine()),
              Long.parseLong(sc.nextLine())));
    }
    String tim = sc.nextLine();
    for (NV nv : ar) {
      if (nv.chucvu.equals(tim)) System.out.println(nv);
    }
  }
}
