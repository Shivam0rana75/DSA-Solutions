import java.util.*;
public class floorAndCiel {
    public static void main(String[] args) {
        int [] arr={1,3,5,8,12,15,20,35};
        System.out.println(Arrays.toString(FAC(arr,22)));
    }
    static int []FAC(int []nums , int target){
        int[] ans=new int[2];
        int start=0;
        int end=nums.length-1;

        for (int i = 0; i < nums.length; i++) {
        int mid=(start+end)/2;
        if(nums[mid]==target){
            ans[0]=nums[mid];
            ans[1]=nums[mid];
            return ans;
        }
        if(nums[mid]>target){
            
            end=mid-1;
        }
        if(nums[mid]<target){
            start=mid;
        }
        if(i==nums.length-1){
            ans[0]=nums[mid];
            ans[1]=nums[mid+1];
        }
            
        }
        
        return ans; 
    }
}
