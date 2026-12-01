import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Scanner;

/** J05032trenhatgianhat */
public class J05032trenhatgianhat {
  public static class nguoi {
    String ten;
    Date e;

    public nguoi(String ten, String ngay) throws ParseException {
      this.ten = ten;
      SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
      this.e = f.parse(ngay);
    }

    @Override
    public String toString() {
      return this.ten;
    }
  }

  public static void main(String[] args) throws ParseException {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    ArrayList<nguoi> ar = new ArrayList<>();
    while (t-- > 0) {
      ar.add(new nguoi(sc.next(), sc.next()));
    }
    Collections.sort(
        ar,
        (nguoi a, nguoi b) -> {
          return a.e.compareTo(b.e);
        });

    System.out.println(ar.get(ar.size() - 1));
    System.out.println(ar.get(0));
  }
}
