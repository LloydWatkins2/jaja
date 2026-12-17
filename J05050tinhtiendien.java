import java.util.ArrayList;
import java.util.Scanner;

/**
 * J05050tinhtiendien
 */
public class J05050tinhtiendien {
    public static class tinhtien {

        String makh;
        long heso, thanhtien, phutroi, tongtien;

        public tinhtien(int cnt, String loaisd, long old, long neww) {
            this.makh = String.format("KH%02d", cnt);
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
            if (temp < 50) {
                this.phutroi = 0;
            } else if (temp < 101) {
                this.phutroi = Math.round(this.thanhtien * 0.35+1e-8);
            } else if(temp>=100){
                this.phutroi = this.thanhtien;
            }
            this.tongtien = this.phutroi + this.thanhtien;

        }

        @Override
        public String toString() {

            return String.format("%s %d %d %d %d", this.makh, this.heso, this.thanhtien, this.phutroi, this.tongtien);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cnt = 1;
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<tinhtien> ar = new ArrayList<>();
        while (t-- > 0) {
            ar.add(new tinhtien(cnt++, sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine())));
        }
        for (tinhtien temp : ar) {
            System.out.println(temp);
        }
    }
}