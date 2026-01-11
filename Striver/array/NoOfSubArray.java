package Striver.array;

public class NoOfSubArray {
    public static void main(String[] args) {
        int [] nums = {1,2,3};
        System.out.println(subarray(nums, 3));
    }
    static int subarray(int [] nums,int k) {
        int count=0;
        int sum=0;
        int pointer = 0;

        for (int i = 0; i < nums.length; i++) {
            sum+=nums[i];
            while(sum>k){
                sum-=nums[pointer];
                pointer++;
            }
            if(sum==k){
                count++;
               
            }
        }
        return count;

    }
}
