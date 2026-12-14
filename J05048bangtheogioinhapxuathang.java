import java.util.ArrayList;
import java.util.Scanner;

/** J05048bangtheogioinhapxuathang */
public class J05048bangtheogioinhapxuathang {
  public static class bak {
    String mah;
    long nhap, xuat, dongia, tien, thue;

    public bak(String mah, long nhap) {
      this.mah = mah;
      this.nhap = nhap;
      if (this.mah.charAt(0) == 'A') this.xuat = Math.round(this.nhap * 0.6);
      else if (this.mah.charAt(0) == 'B') this.xuat = Math.round(this.nhap * 0.7);
      if (this.mah.charAt(this.mah.length() - 1) == 'Y') this.dongia = 110000;
      else if (this.mah.charAt(this.mah.length() - 1) == 'N') this.dongia = 135000;
      this.tien = this.xuat * this.dongia;
      if (this.mah.charAt(0) == 'A' && this.mah.charAt(this.mah.length() - 1) == 'Y')
        this.thue = Math.round(this.tien * 0.08);
      if (this.mah.charAt(0) == 'A' && this.mah.charAt(this.mah.length() - 1) == 'N')
        this.thue = Math.round(this.tien * 0.11);
      if (this.mah.charAt(0) == 'B' && this.mah.charAt(this.mah.length() - 1) == 'Y')
        this.thue = Math.round(this.tien * 0.17);
      if (this.mah.charAt(0) == 'B' && this.mah.charAt(this.mah.length() - 1) == 'N')
        this.thue = Math.round(this.tien * 0.22);
    }

    @Override
    public String toString() {
      return String.format(
          "%s %d %d %d %d %d", this.mah, this.nhap, this.xuat, this.dongia, this.tien, this.thue);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    ArrayList<bak> ar = new ArrayList<>();
    while (t-- > 0) {
      ar.add(new bak(sc.nextLine(), Long.parseLong(sc.nextLine())));
    }
    for (bak bak : ar) {
      System.out.println(bak);
    }
  }
}
