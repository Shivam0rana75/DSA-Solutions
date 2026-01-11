package Striver.array;
import java.util.*;
public class fifth {
    public static void main(String[] args) {
        int [] arr = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(arr));
    }
    static int  removeDuplicates(int[] nums){
        int count=0;
        for (int i = 1; i < nums.length; i++) {
            if(nums[i]!=nums[i-1]){
                nums[count+1]=nums[i];
                count+=1;
            }
        }
        System.out.println(Arrays.toString(nums));
        return count+1;
    }
}
