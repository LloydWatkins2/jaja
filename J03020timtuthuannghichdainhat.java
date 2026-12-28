import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

/**
 * J03020timtuthuannghichdainhat
 */
public class J03020timtuthuannghichdainhat {
    static boolean check(String s){
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)!=s.charAt(s.length()-i-1)) return  false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        LinkedHashMap<String,Integer> lm=new LinkedHashMap<>();
        long maxl=0;
        while (sc.hasNext()) {
            String t=sc.next();
            if (check(t)) {
                maxl=Math.max(maxl, t.length());
                lm.putIfAbsent(t, 0);
                lm.put(t, lm.get(t)+1);
            }

        }
        for (String string : lm.keySet()) {
            if (string.length()==maxl) {
                System.out.println(string+" "+lm.get(string));
            }
        }
    }
}