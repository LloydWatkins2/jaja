import java.util.Scanner;

/**
 * J04016tichhaidoituongmatran
 */
public class J04016tichhaidoituongmatran {
    public static class Matrix {
        int n,m;
        int[][] ar;
        public Matrix(int n,int m){
            this.n=n;
            this.m=m;
            this.ar=new int[n][m];
        }
        public void nextMatrix(Scanner sc){
            for (int i = 0; i < this.n; i++) {
                for (int j = 0; j < this.m; j++) {
                    this.ar[i][j]=sc.nextInt();
                }
            }
        }
        public String mul(Matrix b){
            Matrix ans=new Matrix(this.n, b.m);
            for (int i = 0; i < this.n; i++) {
                for (int j = 0; j < b.m; j++) {
                    for (int j2 = 0; j2 < this.m; j2++) {
                        ans.ar[i][j]+=this.ar[i][j2]*b.ar[j2][j];
                    }
                }
            }
            String an="";
            for (int i = 0; i < ans.n; i++) {
                for (int j = 0; j < ans.m; j++) {
                    an+=(ans.ar[i][j]+" ");
                }
                an+="\n";
            }
            return an;

        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();
        Matrix a = new Matrix(n, m);
        a.nextMatrix(sc);
        Matrix b = new Matrix(m, p);
        b.nextMatrix(sc);
        System.out.println(a.mul(b));
    }
}