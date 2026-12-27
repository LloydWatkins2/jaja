import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Scanner;

/**
 * JKT014dautuchungkhoan
 */
public class JKT014dautuchungkhoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] ar = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                ar[i] = sc.nextLong();
            }
            Deque<Integer> st = new ArrayDeque<>();
            ArrayList<Integer> ans = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                if (st.isEmpty()) {
                    st.push(i);
                    ans.add(i);
                } else {
                    while (!st.isEmpty() && ar[st.peek()] <= ar[i]) {
                        st.pop();
                    }
                    if (st.isEmpty()) {
                        st.push(i);
                        ans.add(i);
                    } else {
                        ans.add(i - st.peek());
                        st.push(i);
                    }
                }
            }
            for (int integer : ans) {
                System.out.print(integer + " ");
            }
            System.out.println();
        }
    }

}