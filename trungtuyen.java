import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

/**
 * trungtuyen
 */
public class trungtuyen {
    public static class thising {

        String mats, ten;
        double diemut, diemxetuyen;

        public thising(String mats, String ten, double toan, double ly, double hoa) {
            this.mats = mats;
            this.ten = ten;
            String kv = mats.substring(0, 3);
            if (kv.equals("KV1")) {
                this.diemut = 0.5;
            } else if (kv.equals("KV2")) {
                this.diemut = 1.0;
            } else if (kv.equals("KV3")) {
                this.diemut = 2.5;
            }
            this.diemxetuyen = ((toan * 2) + ly + hoa + this.diemut) + 1e-8;

        }

        @Override
        public String toString() {
            String dut = String.format("%.1f", this.diemut);
            String dxt = String.format("%.1f", this.diemxetuyen);
            if (dut.endsWith("0"))
                dut = dut.substring(0, dut.length() - 2);
            if (dxt.endsWith("0"))
                dxt = dxt.substring(0, dxt.length() - 2);
            return String.format("%s %s %s %s", this.mats, this.ten, dut, dxt);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<thising> ar = new ArrayList<>();
        while (t-- > 0) {
            ar.add(new thising(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine())));
        }
        Collections.sort(ar, (thising a, thising b) -> {
            long x = Math.round(a.diemxetuyen * 10);
            long y = Math.round(b.diemxetuyen * 10);
            if (x != y) {
                return Long.compare(y, x); // điểm giảm dần
            }
            return a.mats.compareTo(b.mats);
        });
        int chitieu = sc.nextInt();
        double tieuchuan = ar.get(chitieu - 1).diemxetuyen;
        System.out.printf("%.1f\n", tieuchuan);
        for (thising i : ar) {
            if (i.diemxetuyen>=tieuchuan) {
                System.out.println(i + " " + "TRUNG TUYEN");
            } else {
                System.out.println(i + " TRUOT");
            }
        }
    }
}