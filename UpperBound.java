public class UpperBound {
    public static int upperBound(int []nums , int x){
        int high=nums.length-1;
        int low=0;
        int ans=nums.length;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>x){
                ans=mid;
                high=mid-1;
            }else if(nums[mid]<=x){
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] nums={-1,0,3,5,9,12};
        int target = 9;
        System.out.println(upperBound(nums, target));
    }
}
