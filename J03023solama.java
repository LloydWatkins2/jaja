import java.util.HashMap;
import java.util.Scanner;

public class J03023solama {
    static HashMap<Character, Integer> hm = new HashMap<>();

    static int cal(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int x = hm.get(s.charAt(i));
            if (i + 1 < s.length() && x < hm.get(s.charAt(i + 1)))
                sum -= x;
            else
                sum += x;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        hm.put('I', 1);
        hm.put('V', 5);
        hm.put('X', 10);
        hm.put('L', 50);
        hm.put('C', 100);
        hm.put('D', 500);
        hm.put('M', 1000);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(cal(sc.next()));
        }

    }
}
