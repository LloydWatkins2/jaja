import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * JKT015gobanphim
 */
public class JKT015gobanphim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        Deque<Character> l = new ArrayDeque<>();
        Deque<Character> r = new ArrayDeque<>();
        for (char character : st.toCharArray()) {
            if (character == '-') {
                if (!l.isEmpty()) {
                    l.pop();
                }
            } else if (character == '<') {
                if (!l.isEmpty()) {
                    r.push(l.pop());
                }
            } else if (character == '>') {
                if (!r.isEmpty()) {
                    l.push(r.pop());

                }
            } else {
                l.push(character);
            }
        }
        while (!l.isEmpty())
            r.push(l.pop());
        while (!r.isEmpty())
            System.out.print(r.pop());

    }

}