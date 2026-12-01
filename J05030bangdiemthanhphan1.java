import java.util.Scanner;
import java.util.TreeSet;

/** J05030bangdiemthanhphan1 */
public class J05030bangdiemthanhphan1 {
  public static class sv implements Comparable<sv> {
    String masv, ten, lop;
    String d1, d2, d3;

    public sv(String masv, String ten, String lop, String d1, String d2, String d3) {
      this.masv = masv;
      this.ten = ten;
      this.lop = lop;
      this.d1 = d1;
      this.d2 = d2;
      this.d3 = d3;
    }

    @Override
    public int compareTo(J05030bangdiemthanhphan1.sv b) {
      return this.masv.compareTo(b.masv);
    }

    @Override
    public String toString() {
      return String.format(
          "%s %s %s %s %s %s", this.masv, this.ten, this.lop, this.d1, this.d2, this.d3);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    TreeSet<sv> ts = new TreeSet<>();
    while (t-- > 0) {
      ts.add(
          new sv(
              sc.nextLine(),
              sc.nextLine(),
              sc.nextLine(),
              sc.nextLine(),
              sc.nextLine(),
              sc.nextLine()));
    }
    int cnt = 1;
    for (sv sv : ts) {
      System.out.println(cnt + " " + sv);
      cnt++;
    }
  }
}
