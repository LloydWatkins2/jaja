import java.math.BigInteger;
import java.util.Scanner;

/**
 * J03018timsodu các số dư của 1^n mod 5=1(với mọi n) các số dư của 2^n và 3^n mod 5=1(lặp lại sau
 * mỗi 4 n liên tiếp-> =2(3)^(n mod 4) mod 5) các số dư của 4^n mod 5=1(lặp lại sau mỗi 2 n liên
 * tiếp-> =4^(n mod 2) mod 5)
 * ví dụ 2^n:
    * 2^1 mod 5=2
    * 2^2 mod 5=4
    * 2^3 mod 5=3
    * 2^4 mod 5=1
    * 2^5 mod 5=2
    * 2^6 mod 5=4
 * .......
 * -> lặp lại ở với chu kì bằng 4.
 */
public class J03018timsodu {
  static int pow(int a, int b) {
    if (b == 0) {
      return 1;
    }
    int temp = pow(a, b / 2);
    if (b % 2 == 0) {
      return temp * temp;
    } else {
      return temp * temp * a;
    }
  }

  public static int solve(BigInteger n) {

    int a = Integer.parseInt(n.mod(BigInteger.valueOf(4)).toString());
    int b = Integer.parseInt(n.mod(BigInteger.valueOf(2)).toString());
    int s = 1 + pow(2, a) + pow(3, a) + pow(4, b);
    return s % 5;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      System.out.println(solve(new BigInteger(sc.next())));
    }
  }
}
