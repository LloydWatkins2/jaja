import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 * sokhonggiamtronghaifilenhiphan
 */
public class sokhonggiamtronghaifilenhiphan {
    public static boolean tang(int i) {
        String b = Integer.toString(i);
        if (b.length() < 2)
            return false;
        for (int j = 1; j < b.length(); j++) {
            if (b.charAt(j) < b.charAt(j - 1))
                return false;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        ObjectInputStream sc1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream sc2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        ArrayList<Integer> a1 = (ArrayList<Integer>) sc1.readObject();
        ArrayList<Integer> a2 = (ArrayList<Integer>) sc2.readObject();
        int[] c1 = new int[100005];
        int[] c2 = new int[100005];
        for (int i : a1) {
            if (tang(i))
                c1[i]++;
        }
        for (int i : a2) {
            if (c1[i] != 0)
                c2[i]++;
        }
        for (int i = 10; i < 100005; i++) {
            if (c1[i] > 0 && c2[i] > 0) {
                System.out.println(i + " " + c1[i] + " " + c2[i]);
            }
        }
    }
}