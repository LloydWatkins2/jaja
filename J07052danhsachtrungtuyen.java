import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * J07052danhsachtrungtuyen
 */
public class J07052danhsachtrungtuyen {
    /**
     * ts static
     */
    static String chuanhoaten(String s) {
        String ans = "";
        for (String string : s.trim().split("\\s+")) {
            String k = string.toLowerCase().trim();
            ans += (Character.toString(k.charAt(0)).toUpperCase() + k.substring(1)) + " ";
        }
        return ans.trim();
    }

    public static class ts {
        String mats, ten;
        double diemut, diemxetuyen;

        public ts(String mats, String ten, double toan, double ly, double hoa) {
            this.mats = mats;
            this.ten = chuanhoaten(ten);
            String kv = mats.substring(0, 3);
            if (kv.equals("KV1"))
                this.diemut = 0.5;
            if (kv.equals("KV2"))
                this.diemut = 1.0;
            if (kv.equals("KV3"))
                this.diemut = 2.5;
            this.diemxetuyen = toan * 2 + ly + hoa + this.diemut;
        }

        @Override
        public String toString() {
            String dut = String.format("%.1f", this.diemut);
            String dxt = String.format("%.1f", this.diemxetuyen);
            if (dxt.endsWith(".0"))
                dxt = dxt.substring(0, dxt.length() - 2);
            if (dut.endsWith(".0"))
                dut = dut.substring(0, dut.length() - 2);
            return String.format("%s %s %s %s", this.mats, this.ten, dut, dxt);
        }

    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("THISINH.in"));
        // Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<ts> ar = new ArrayList<>();
        while (t-- > 0) {
            ar.add(new ts(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine())));
        }
        Collections.sort(ar, (ts a, ts b) -> {
            long x = Math.round(a.diemxetuyen*10);
            long y = Math.round(b.diemxetuyen*10);
            if (x != y) {
                return Long.compare(y,x);
            }
            return a.mats.compareTo(b.mats);
        });
        int tc = sc.nextInt();
        double chuan = ar.get(tc - 1).diemxetuyen;
        System.out.printf("%.1f\n", chuan);
        for (ts ts : ar) {
            if (ts.diemxetuyen >= chuan)
                System.out.println(ts + " TRUNG TUYEN");
            else
                System.out.println(ts + " TRUOT");
        }
    }
}