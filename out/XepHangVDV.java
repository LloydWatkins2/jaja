import java.util.*;

public class XepHangVDV {
  public static class VDV implements Comparable<VDV> {
    static int i = 1;
    String ma, ten, ns, xp, vd, thuc, uutien, xh;
    int tuoi, hang, ut;

    public VDV(String ten, String ns, String xp, String vd) {
      this.ma = String.format("VDV%02d", i++);
      this.ten = ten;
      this.ns = ns;
      this.xp = xp;
      this.vd = vd;

      int h = Integer.parseInt(this.vd.substring(0, 2)) - Integer.parseInt(this.xp.substring(0, 2));
      int m = Integer.parseInt(this.vd.substring(3, 5)) - Integer.parseInt(this.xp.substring(3, 5));
      int s = Integer.parseInt(this.vd.substring(6)) - Integer.parseInt(this.xp.substring(6));
      this.thuc = String.format("%02d:%02d:%02d", h, m, s);

      this.tuoi = 2021 - Integer.parseInt(this.ns.substring(6));
      if (this.tuoi >= 32) this.ut = 3;
      else if (this.tuoi >= 25) this.ut = 2;
      else if (this.tuoi >= 18) this.ut = 1;
      else this.tuoi = 0;
      this.uutien = "00:00:0" + this.ut;

      int ht = Integer.parseInt(this.thuc.substring(0, 2)) - Integer.parseInt(this.uutien.substring(0, 2));
      int mt = Integer.parseInt(this.thuc.substring(3, 5)) - Integer.parseInt(this.uutien.substring(3, 5));
      int st = Integer.parseInt(this.thuc.substring(6)) - Integer.parseInt(this.uutien.substring(6));
      if (st < 0) {
        st += 60;
        mt -= 1;
      }
      this.xh = String.format("%02d:%02d:%02d", ht, mt, st);
    }

    @Override
    public int compareTo(VDV other) {
      return Integer.compare(this.hang, other.hang);
    }

    @Override
    public String toString() {
      return String.format("%s %s %s %s %s %d", this.ma, this.ten, this.thuc, this.uutien, this.xh, this.hang);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<VDV> arr = new ArrayList<>();
    ArrayList<String> tg = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      sc.nextLine();
      VDV v = new VDV(sc.nextLine(), sc.next(), sc.next(), sc.next());
      arr.add(v);
      tg.add(v.xh);
    }
    
    Collections.sort(tg);
    HashMap<String, Integer> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      if (map.get(tg.get(i)) == null) map.put(tg.get(i), i + 1);
    }

    for (VDV x : arr) {
      x.hang = map.get(x.xh);
      // System.out.println(x);
    }

    Collections.sort(arr);
    for (VDV x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}