public class LowerBound {
    public static int lowerBound(int []nums , int target){
        int ans=-1;
        int low=0;
        int high=nums.length-1;
        while(low<high){
            int mid=(low+high)/2;
            if(nums[mid]>target){
                ans=mid;
                high=mid-1;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                ans=mid;
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] nums={-1,0,3,5,9,12};
        int target = 9;
        System.out.println(lowerBound(nums, target));
    }
}