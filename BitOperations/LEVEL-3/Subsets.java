import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Subsets {

    static void subsets(int[] nums) {
        int n = nums.length;
        int total_combinations = 1 << n;
        for (int mask = 0; mask < total_combinations; mask++) {
            List<Integer> subset = new ArrayList<>();

            for(int i = 0;i<n;i++){
                if((mask & (1<<i)) !=0 ){
                    subset.add(nums[i]);
                }
            }
            System.out.println(subset);

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        subsets(nums);

        sc.close();

    }
}