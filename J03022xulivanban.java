import java.util.Scanner;

/**
 * J03022xulivanban
 */
public class J03022xulivanban {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String se="";
        while (sc.hasNextLine()) {
            se+=sc.nextLine();
        }
        String[] st=se.trim().split("[.?!]");
        for (String string : st) {
            String t=string.toLowerCase().trim();
            String[] te=t.split("\\s+");
            String ans=te[0].substring(0,1).toUpperCase()+te[0].substring(1)+" ";
            for (int i = 1; i < te.length; i++) {
                ans+=te[i]+" ";
            }
            System.out.println(ans);
        }

    }
}