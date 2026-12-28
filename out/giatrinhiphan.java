import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 * giatrinhiphan
 */
public class giatrinhiphan {
    static long dec(String bin){
        long ans=0;
        for (char c : bin.toCharArray()) {
            ans=ans*2+(c-'0');
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        ObjectInputStream sc = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ArrayList<String> take = (ArrayList<String>) sc.readObject();
        for (String st : take) {
            String bin = "";
            for (char chr : st.toCharArray()) {
                if (chr == '1' || chr == '0')
                    bin += Character.toString(chr);
            }

            System.out.println(bin + " " + dec(bin));
        }
    }
}