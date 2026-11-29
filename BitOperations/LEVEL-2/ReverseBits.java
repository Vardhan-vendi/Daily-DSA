import java.util.Scanner;

public class ReverseBits {

    static int reverseBit(int num){
        int valid_bits = 0;
        if(num == 0){
            return 0;
        }
        int temp = num;
        while(temp > 0){
            temp = temp >>>1;
            valid_bits++ ;
        }
        int rev = 0;
        for(int i=0;i<valid_bits;i++){

            rev = (rev << 1) |  (num & 1);
            num =  num >>1;
            
            // if((num & 1) == 0){
            //     rev = rev << 1;
            //     num = num >> 1;
            // }
            // else{
            //     rev = (rev << 1) | 1;
            //     num = num >>1;
            // }

            
        }
        return rev;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.print(reverseBit(num));
    }
}
