package Striver.array;
import java.util.*;
public class FourSum {
    public static void main(String[] args) {
        int []arr={1000000000,1000000000,1000000000,1000000000};
        System.out.println(fourSum(arr,-294967296));
    }
    static  List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>>ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if(i!=0 && nums[i]==nums[i-1] )continue;
            for (int j = i+1; j < nums.length; j++) {
                if(j>i+1 && nums[j]==nums[j-1] )continue;
                int k=j+1;
                int l=nums.length-1;
                
                while(k<l){
                     long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if(sum<target){
                        k++;
                    }else if(sum>target){
                        l--;
                    }else{
                        List<Integer>SubAns=new ArrayList<>();
                        SubAns.add(nums[i]);
                        SubAns.add(nums[j]);
                        SubAns.add(nums[k]);
                        SubAns.add(nums[l]);
                        if(!ans.contains(SubAns)){
                             ans.add(SubAns);
                        }
                       
                        k++;
                        l--;
                        while (k < l && nums[k] == nums[k - 1]) k++;
                        while (k < l && nums[l] == nums[l + 1]) l--;


                    }
                }
            }
        }
        
        return ans;
    }
}



