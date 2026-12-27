import java.util.Scanner;

/**
 * J05063tongdathuc
 */
public class J05063tongdathuc {
    public static class DaThuc {
        long[] heso = new long[10001];

        public DaThuc() {
        }

        public DaThuc(String s) {
            for (String l : s.split("\\+")) {
                String[] p = l.trim().split("\\D+");
                this.heso[Integer.parseInt(p[1])] += Long.parseLong(p[0]);
            }
        }

        public DaThuc cong(DaThuc q) {
            DaThuc ans = new DaThuc();
            for (int i = 0; i < 10001; i++) {
                ans.heso[i] = this.heso[i] + q.heso[i];
            }
            return ans;
        }

        @Override
        public String toString() {
            String sb="";
            for (int i = 10000; i >= 0; i--) { // bậc giảm dần
                if (this.heso[i] != 0) {
                    if (sb.length() > 0) sb=sb+" + ";
                    sb+=Long.toString(this.heso[i])+"*x^"+i;
                }
            }
            return sb;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}