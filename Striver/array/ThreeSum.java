package Striver.array;
import java.util.*;
public class ThreeSum {
    public static void main(String[] args) {
        int []nums={-1,0,1,2,-1,-4};
        System.out.println(threeSum(nums));
    }
   static List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> ans = new ArrayList<>();
    Arrays.sort(nums);

    for (int i = 0; i < nums.length; i++) {
        if (i != 0 && nums[i] == nums[i - 1]) continue; 

        int j = i + 1;
        int k = nums.length - 1;

        while (j < k) {
            int sum = nums[i] + nums[j] + nums[k];

            if (sum == 0) {
                List<Integer> subAns = new ArrayList<>();
                subAns.add(nums[i]);
                subAns.add(nums[j]);
                subAns.add(nums[k]);
                ans.add(subAns);

                j++;
                k--;

                while (j < k && nums[j] == nums[j - 1]) j++;
                while (j < k && nums[k] == nums[k + 1]) k--;

            } else if (sum < 0) {
                j++;
            } else {
                k--;
            }
        }
    }
    return ans;
}

}
