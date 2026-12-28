import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

/**
 * tongtichcacsokhacnhau
 */
public class tongtichcacsokhacnhau {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        HashSet<Long> hm = new HashSet<>();
        while (sc.hasNextLong()) {
            hm.add(sc.nextLong());
        }
        long sum=0;
        long tich=1;
        for (long string : hm) {
            sum+=string;
            tich*=string;
        }
        System.out.println(sum);
        System.out.println(tich);


    }
}