
import java.util.Scanner;




public class XorOfN {

    //normal approach
    // time complexity : O(N)
    static int xorOfN(int n){
        int res =0;
        
        for (int i = 1;i<=n;i++){
            res = res ^ i;
        }
        return res;
    }
    static int OptimizedXorOfN(int n){

        switch (n%4) {
            case 0 -> {
                return n;
            }
            case 1 -> {
                return 1;
            }
            case 2 -> {
                return (n+1);
            }
            case 3 -> {
                return 0;
            }
            default -> throw new AssertionError();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(OptimizedXorOfN(n));
        System.out.println(xorOfN(n));
    }
}
