package Leetcode;
import java.util.*;
public class First {
    public static void main(String[] args) {
        int [] nums = {2,7,11,15};
        int target = 9;
        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
    static int [] twoSum(int []arr , int target){
       int [] ans = {-1,-1};
       for (int i = 0; i < arr.length-1; i++) {
        for(int j=0 ; j<arr.length-1 ; j++){
            if(target == arr[i] + arr[j]){
                ans[0]=i;
                ans[1]=j;
                return ans;
            }
        }
       }
       return ans;
    }
}
