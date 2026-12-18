import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

/**
 * J05051sapxepbangtinhtiendien
 */
public class J05051sapxepbangtinhtiendien {
    public static class bak {

        String mak;
        long heso, thanhtien, phutroi, tinhtien;

        public bak(int cnt, String loaisd, long old, long neww) {
            this.mak = String.format("KH%02d", cnt);
            if (loaisd.equals("KD"))
                this.heso = 3;
            if (loaisd.equals("NN"))
                this.heso = 5;
            if (loaisd.equals("TT"))
                this.heso = 4;
            if (loaisd.equals("CN"))
                this.heso = 2;
            long temp = neww - old;
            this.thanhtien = temp * this.heso * 550;
            if (temp < 50)
                this.phutroi = 0;
            else if (temp < 101)
                this.phutroi = Math.round(this.thanhtien * 0.35 + 1e-8);
            else
                this.phutroi = this.thanhtien;
            this.tinhtien = this.phutroi + this.thanhtien;
        }
        @Override
        public String toString() {
            return String.format("%s %d %d %d %d", this.mak,this.heso,this.thanhtien,this.phutroi,this.tinhtien);
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        ArrayList<bak> ar = new ArrayList<>();
        int cnt = 1;
        sc.nextLine();
        while (t-- > 0) {
            ar.add(new bak(cnt++, sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine())));
        }
        Collections.sort(ar,(a,b)->Long.compare(b.tinhtien, a.tinhtien));
        for (bak bak : ar) {
            System.out.println(bak);
        }
    }
}