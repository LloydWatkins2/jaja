import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Scanner;


/**
 * JKT013solocphat
 */
public class JKT013solocphat {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            Deque<String> q=new ArrayDeque<>();
            ArrayList<String> choices=new ArrayList<>();
            choices.add("6");
            choices.add("8");
            q.offer("6");
            q.offer("8");
            Deque<String> st=new ArrayDeque<>();
            while(!q.isEmpty()){
                String top=q.poll();
                if(top.length()>n){
                    break;
                }
                st.push(top);
                for (String iString : choices) {
                    q.offer(top+iString);
                }

            }
            System.out.println(st.size());
            while (!st.isEmpty()) {
                System.out.print(st.pop()+" ");
            }
            System.out.println();
        }
    }
}