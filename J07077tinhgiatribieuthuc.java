import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * J07077tinhgiatribieuthuc
 */
public class J07077tinhgiatribieuthuc {
    static boolean isN(char a) {
        return a <= '9' && a >= '0';
    }

    static int priority(char e) {
        if (e == '(')
            return 0;
        if (e == '+' || e == '-')
            return 1;
        else
            return 2;
    }

    static long tinh(long a, long b, char op) {
        if (op == '+')
            return a + b;
        else if (op == '-')
            return a - b;
        else if (op == '*')
            return a * b;
        else
            return a / b;

    }

    static void solve(String s) {
        Deque<Long> st = new ArrayDeque<>();
        Deque<Character> ops = new ArrayDeque<>();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (isN(c)) {
                String temp = "";
                while (i < s.length() && isN(s.charAt(i))) {
                    temp += Character.toString(s.charAt(i));
                    i++;
                }
                st.push(Long.parseLong(temp));
                i--;
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.peek().equals('(')) {
                    long b = st.pop();
                    long a = st.pop();
                    char op = ops.peek();
                    st.push(tinh(a, b, op));
                    ops.pop();
                }
                ops.pop();
            } else if ("+-*/".indexOf(c) >= 0) {
                if (ops.isEmpty()) {
                    ops.push(c);
                } else {
                    while (!ops.isEmpty() && priority(ops.peek()) >= priority(c)) {
                        long b = st.pop();
                        long a = st.pop();
                        char op = ops.peek();
                        st.push(tinh(a, b, op));
                        ops.pop();
                    }
                    ops.push(c);
                }
            }
            i++;
        }
        while (!ops.isEmpty()) {
            long b = st.pop();
            long a = st.pop();
            char op = ops.pop();
            st.push(tinh(a, b, op));
        }
        System.out.println(st.pop());
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("BIEUTHUC.in"));
        int t = sc.nextInt();
        sc.nextLine();
        while (t-- > 0) {
            solve(sc.nextLine());
        }
    }
}