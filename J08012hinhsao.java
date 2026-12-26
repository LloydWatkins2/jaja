import java.util.HashMap;
import java.util.Scanner;

/**
 * J08012hinhsao
 */
public class J08012hinhsao {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Integer> bac = new HashMap<>();
        int t = sc.nextInt();
        for (int i = 1; i <= t; i++) {
            bac.put(i, 0);
        }
        for (int i = 0; i < t-1; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            bac.put(a, bac.get(a) + 1);
            bac.put(b, bac.get(b) + 1);
        }
        boolean flag = false;
        for (int dinh : bac.keySet()) {
            if (bac.get(dinh) != 1 && bac.get(dinh) != t - 1) {
                flag = true;
                break;
            }
        }
        if (flag) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
        }

    }
}