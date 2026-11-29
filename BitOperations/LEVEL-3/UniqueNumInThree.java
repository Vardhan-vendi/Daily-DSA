import java.util.Scanner;

public class UniqueNumInThree{
    static int uniqueNum(int[] nums){
        int res = 0;

        for(int i = 0;i<32;i++){
            int count = 0;

            for(int num : nums){
                if((num & (1<<i))!=0){
                    count ++;
                }
            }

            if((count % 3) != 0 ){
                res = res | (1<<i);
            }

        }
        return res;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();

        int[] nums = new int[n];

        for(int i =0 ;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(uniqueNum(nums));
    }
}