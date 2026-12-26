import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * J08010timtuthuannghichdainhat
 */
public class J08010timtuthuannghichdainhat {
    static class word {
        int index, stt;
        String tu;

        public word(int index, int stt, String tu) {
            this.index = index;
            this.stt = stt;
            this.tu = tu;
        }

        @Override
        public String toString() {
            return String.format("%s %d", this.tu, this.stt);
        }

    }

    static boolean tn(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int index = 0;
        ArrayList<word> ar = new ArrayList<>();
        while (sc.hasNextLine()) {
            String[] str = sc.nextLine().split("\\s+");
            for (String iString : str) {
                if (iString.isEmpty() || !tn(iString))
                    continue;
                boolean te = false;
                for (word a : ar) {
                    if (a.tu.equals(iString)) {
                        a.stt += 1;
                        te = true;
                    }
                }
                if (!te) {
                    word e = new word(index, 1, iString);
                    ar.add(e);
                    index++;
                }
            }
        }
        Collections.sort(ar, (word a, word b) -> {
           
            return b.tu.length() - a.tu.length();
        });
        int le = ar.get(0).tu.length();
        for (word i : ar) {
            if (le == i.tu.length()) {
                System.out.println(i);
            }
        }
    }

}