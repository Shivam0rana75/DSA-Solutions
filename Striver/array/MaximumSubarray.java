package Striver.array;

public class MaximumSubarray {
    public static void main(String[] args) {
        int [] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(Max(arr));       
    }
    static int Max(int [] arr){
        int maxsum=Integer.MIN_VALUE;
        int sum=0;
        if(arr.length==1){
            return arr[0];
        }
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
            maxsum=Math.max(maxsum, sum);
            if(sum<0){
                sum=0;
            }
            
        }
        return maxsum;
    }
    
}
