import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

/**
 * J08011lietkevadem
 */
public class J08011lietkevadem {
    public static class lk {

        String so;
        int soluong;

        public lk(String so) {
            this.so = so;
            this.soluong = 1;
        }

        @Override
        public String toString() {
            return String.format("%s %d", this.so, this.soluong);
        }
    }
    static boolean khonggiam(String s){
        for (int i=1;i<s.length();i++){
            if(s.charAt(i)<s.charAt(i-1)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<lk> ar=new ArrayList<>();
        while (sc.hasNext()) {
            String so=sc.next();
            if(!khonggiam(so)) continue;
            boolean tr=false;
            for (lk ik : ar) {
                if(ik.so.equals(so)){
                    ik.soluong+=1;
                    tr=true;
                }
            }
            if(!tr){
                ar.add(new lk(so));
            }
        }
        Collections.sort(ar,(lk a,lk b)->{
            return b.soluong-a.soluong;
        });
        for (lk lk : ar) {
            System.out.println(lk);
        }
    }
}