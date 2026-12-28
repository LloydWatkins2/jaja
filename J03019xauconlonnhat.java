import java.util.Scanner;

/**
 * J03019xauconlonnhat
 */
public class J03019xauconlonnhat {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        char best='a';
        StringBuilder bd=new StringBuilder();
        for (int i = s.length()-1; i >= 0; i--) {
            if(s.charAt(i)>=best){
                best=s.charAt(i);
                bd.append(best);    
            }
        }
        System.out.println(bd.reverse());
    }
}