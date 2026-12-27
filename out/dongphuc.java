import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

/**
 * dongphuc
 */
public class dongphuc {
    public static class sinhvien {

        String masv, ten, lop, mail, sodt, gt;

        public sinhvien(String masv, String ten, String lop, String mail, String sodt, String gt) {
            this.masv = masv;
            this.ten = ten;
            this.lop = lop;
            this.mail = mail;
            this.sodt = sodt;
            this.gt = gt;
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %s %s", this.masv, this.ten, this.lop, this.mail, this.sodt);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        Scanner sc1 = new Scanner(new File("DANGKY.in"));
        Scanner sc2 = new Scanner(new File("TRUYVAN.in"));
        int t = sc.nextInt();
        sc.nextLine();

        ArrayList<sinhvien> ar = new ArrayList<>();
        while (t-- > 0) {
            ar.add(new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(),
                    sc.nextLine()));
        }
        Collections.sort(ar, (sinhvien a, sinhvien b) -> {
            return a.masv.compareTo(b.masv);
        });
        HashMap<String, String> dk = new HashMap<>();
        while (sc1.hasNextLine()) {
            String[] st = sc1.nextLine().split("\\s+");
            dk.put(st[0].trim(), st[1].trim());
        }
        int te = sc2.nextInt();
        sc2.nextLine();
        while (te-- > 0) {
            String[] temp = sc2.nextLine().trim().split("\\s+");
            System.out.printf("DANH SACH SINH VIEN %s DANG KY SIZE %s\n", temp[0].toUpperCase(), temp[1]);
            for (sinhvien iw : ar) {
                if (temp[1].equals(dk.get(iw.masv)) && iw.gt.equals(temp[0])) {
                    System.out.println(iw);
                }
            }

        }
    }
}