import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/**
 * J05056xephangvandongvien2
 */
public class J05056xephangvandongvien2 {
    static class vdv {

        String mavdv, ten;
        long thanhtich, uutien, kq;
        long tuoi, rank;

        static long pri(long age) {
            if (age < 18)
                return 0;
            if (age < 25)
                return 1;
            if (age < 32)
                return 2;
            return 3;
        }

        static String inTime(long sec) {
            long h = sec / 3600;
            long m = (sec - h * 3600) / 60;
            long s = sec - h * 3600 - m * 60;
            return String.format("%02d:%02d:%02d", h, m, s);
        }

        public vdv(int cnt, String ten, String ngaysinh, String start, String end) throws Exception {
            this.mavdv = String.format("VDV%02d", cnt);
            this.ten = ten;
            this.tuoi = 2021 - Long.parseLong(ngaysinh.split("/")[2]);
            SimpleDateFormat f = new SimpleDateFormat("HH:mm:ss");
            long st = f.parse(start).getTime();
            long en = f.parse(end).getTime();
            this.thanhtich = (en - st) / 1000;
            this.uutien = pri(this.tuoi);
            this.kq = this.thanhtich - this.uutien;
        }

        @Override
        public String toString() {
            return this.mavdv + " " + this.ten + " " + inTime(this.thanhtich) + " " + inTime(this.uutien) + " "
                    + inTime(kq)+" "+rank;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<vdv> ar = new ArrayList<>();
        int cnt = 1;
        while (n-- > 0) {
            ar.add(new vdv(cnt++, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        ar.sort((a, b) -> Long.compare(a.kq, b.kq));
        ar.get(0).rank = 1;
        for (int i = 1; i < ar.size(); i++) {
            if (ar.get(i).kq == ar.get(i - 1).kq)
                ar.get(i).rank = ar.get(i - 1).rank;
            else {
                ar.get(i).rank = i+1;
            }
        }
        for (vdv vdv : ar) {
            System.out.println(vdv);
        }

    }
}