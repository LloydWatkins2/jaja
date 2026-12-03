import java.util.*;
import java.util.ArrayList;
import java.util.Scanner;

/** J05042bangxephang */
public class J05042bangxephang {
  public static class bang {
    String ten;
    int sobai;
    long submit;

    public bang(String ten, int sobai, long submit) {
      this.ten = ten;
      this.sobai = sobai;
      this.submit = submit;
    }

    @Override
    public String toString() {
      return String.format("%s %d %d ", this.ten, this.sobai, this.submit);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<bang> ar = new ArrayList<>();
    int t = sc.nextInt();
    while (t-- > 0) {
      sc.nextLine();
      ar.add(new bang(sc.nextLine(), sc.nextInt(), sc.nextLong()));
    }
    Collections.sort(
        ar,
        (bang a, bang b) -> {
          if (a.sobai == b.sobai) {
            if (a.submit == b.submit) {
              return a.ten.compareTo(b.ten);
            }
            return Long.compare(a.submit, b.submit);
          }
          return Integer.compare(b.sobai, a.sobai);
        });
    for (bang bang : ar) {
      System.out.println(bang);
    }
  }
}
