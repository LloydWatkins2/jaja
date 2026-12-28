import java.util.Scanner;

/**
 * J03021dienthoaicucgach
 */
public class J03021dienthoaicucgach {
    static String convert(char x){
        if("ABC".indexOf(x)>-1) return "2";
        if("DEF".indexOf(x)>-1) return "3";
        if("GHI".indexOf(x)>-1) return "4";
        if("JKL".indexOf(x)>-1) return "5";
        if("MNO".indexOf(x)>-1) return "6";
        if("PQRS".indexOf(x)>-1) return "7";
        if("TUV".indexOf(x)>-1) return "8";
        return "9";
    }
    static boolean check(String s){
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)!=s.charAt(s.length()-i-1)) return  false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while (t-->0) {
            String te=sc.nextLine().toUpperCase();
            String ans="";
            for (char ch : te.toCharArray()) {
                ans+=convert(ch);           
            }
            System.out.println(check(ans)?"YES":"NO");
        }
    }
}