import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.TreeMap;

/**
 * songuyentotrong2filenhiphan
 */
public class songuyentotrong2filenhiphan {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        int[] snt = new int[100005];
        snt[0] = snt[1] = 0;

        for (int i = 2; i < 100005; i++)
            snt[i] = 1;
        for (int i = 2; i <= Math.sqrt(100005); i++) {
            if (snt[i] == 1) {
                for (int j = i * i; j < 100005; j += i) {
                    if (snt[j] == 1)
                        snt[j] = 0;
                }
            }
        }

        ObjectInputStream sc1 = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream sc2 = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream("DATA2.in")));
        ArrayList<Integer> a1 = (ArrayList<Integer>) sc1.readObject();
        ArrayList<Integer> a2 = (ArrayList<Integer>) sc2.readObject();
        int[] c1 = new int[10005];
        int[] c2 = new int[10005];
        for (int i : a1) {
            if (snt[i] == 1)
                c1[i]++;
        }
        for (int i : a2) {
            if (c1[i] > 0)
                c2[i]++;
        }
        for (int i = 2; i <= 10000; i++) {
            if (c1[i] > 0 && c2[i] > 0)
                System.out.println(i + " " + c1[i] + " " + c2[i]);
        }

    }
}
// thêm cái buffer vào là ac.!