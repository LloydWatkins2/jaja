import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/** J05046bangkenhapkho */
public class J05046bangkenhapkho {
  public static class bk {
    String mah, name;
    long tienchietkhau, thanhtien;

    public bk(String mah, String name, long soluong, long dongia) {
      this.mah = mah;
      this.name = name;
      long tien = dongia * soluong;
      if (soluong < 5) {
        this.tienchietkhau = 0;
      } else if (soluong < 8) {

        this.tienchietkhau = (long) (tien * 0.01);
      } else if (soluong < 11) {

        this.tienchietkhau = (long) (tien * 0.02);
      } else {

        this.tienchietkhau = (long) (tien * 0.05);
      }
      this.thanhtien = tien - this.tienchietkhau;
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d", this.mah, this.name, this.tienchietkhau, this.thanhtien);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    ArrayList<bk> ar = new ArrayList<>();
    HashMap<String, Integer> hm = new HashMap<>();
    while (t-- > 0) {
      String name = sc.nextLine();
      String[] temp = name.split("\\s+");
      String code = "";
      for (int i = 0; i < 2; i++) {
        code += Character.toUpperCase(temp[i].charAt(0));
      }
      if (hm.containsKey(code)) {
        hm.put(code, hm.get(code) + 1);
      } else {
        hm.put(code, 1);
      }
      ar.add(
          new bk(
              String.format("%s%02d", code, hm.get(code)),
              name,
              Long.parseLong(sc.nextLine()),
              Long.parseLong(sc.nextLine())));
    }
    for (bk bk : ar) {
      System.out.println(bk);
    }
  }
}
