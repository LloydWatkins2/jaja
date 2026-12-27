import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Scanner;

/**
 * danhsachfilm
 */
public class danhsachfilm {
    public static class phim {

        String maphim, tl, ten;
        Date ngay;
        int tap;

        public phim(int cnt, String tl, String ngaykc, String ten, int sotap) throws Exception {
            this.maphim = String.format("P%03d", cnt);
            this.ten = ten;
            this.tl = tl;
            this.tap = sotap;
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            this.ngay = f.parse(ngaykc);
        }

        @Override
        public String toString() {
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            return this.maphim + " " + this.tl + " " + f.format(this.ngay) + " " + this.ten + " " + this.tap;
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        HashMap<String, String> hm = new HashMap<>();
        int cnt = 1;
        sc.nextLine();
        while (n-- > 0) {
            hm.put(String.format("TL%03d", cnt++), sc.nextLine());
        }
        ArrayList<phim> ar = new ArrayList<>();
        int cnt1 = 1;
        while (m-- > 0) {
            ar.add(new phim(cnt1++, hm.get(sc.nextLine()), sc.nextLine(), sc.nextLine(),
                    Integer.parseInt(sc.nextLine())));
        }
        Collections.sort(ar, (phim a, phim b) -> {
            if (a.ngay.compareTo(b.ngay) == 0) {
                if (a.ten.compareTo(b.ten) == 0) {
                    return b.tap - a.tap;
                }
                return a.ten.compareTo(b.ten);
            }
            return a.ngay.compareTo(b.ngay);
        });
        for (phim iterable : ar) {
            System.out.println(iterable);
        }
    }
}