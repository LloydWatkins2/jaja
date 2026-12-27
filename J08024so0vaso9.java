import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Scanner;

public class so0vaso9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            ArrayList<String> choices=new ArrayList<>();
            choices.add("0");
            choices.add("9");
            Deque<String> q=new ArrayDeque<>();
            q.offer("9");
            while (!q.isEmpty()) {
                String st=q.poll();
                Long k=Long.parseLong(st);
                if(k%n==0){
                    System.out.println(k);
                    break;
                }
                for (String i : choices) {
                    q.offer(st+i);
                }
            }

        }
    }
}
