import java.util.Scanner;
public class CountDifferBits {
    
    // approach 1
    static int countDifferBits(int num1,int num2) {
       
        int count = 0 ;
        while (num1 > 0 || num2 > 0) { 
            if ((num1 & 1) != (num2 &1)){
                count ++;
            }
            num1 = num1 >>1;
            num2 = num2 >> 1;
        }
        return count;
    }
    // approach 2
    static int countDifferBitsByXOR(int num1,int num2){
        /// if same bits , returns 0 
        /// now on this XOr, will have the only differ positions with '1's
        /// so now , i will make the RSB to 0 by n & (n-1) and make the count 

        int xor = num1 ^ num2;
        int count =0;
        while (xor > 0) { 
            xor = xor & (xor-1);
            count++;

        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println(countDifferBits(num1, num2));
        System.out.println(countDifferBitsByXOR(num1, num2));
    }
}

