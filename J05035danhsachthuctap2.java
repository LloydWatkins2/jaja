import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class J05035danhsachthuctap2 {
  public static class tts {
    int stt;
    String msv, ten, lop, mail, tt;

    public tts(int stt, String msv, String ten, String lop, String mail, String tt) {
      this.stt = stt;
      this.msv = msv;
      this.ten = ten;
      this.lop = lop;
      this.mail = mail;
      this.tt = tt;
    }

    @Override
    public String toString() {
      return String.format(
          "%d %s %s %s %s %s", this.stt, this.msv, this.ten, this.lop, this.mail, this.tt);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    int stt = 1;
    ArrayList<tts> ar = new ArrayList<>();
    while (t-- > 0) {
      ar.add(
          new tts(
              stt++, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
    }
    Collections.sort(
        ar,
        (tts a, tts b) -> {
          return a.msv.compareTo(b.msv);
        });
    int q = sc.nextInt();
    sc.nextLine();
    while (q-- > 0) {
      String queries = sc.nextLine();
      for (tts tts : ar) {
        if (tts.tt.equals(queries)) {
          System.out.println(tts);
        }
      }
    }
  }
}
