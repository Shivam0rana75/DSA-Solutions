public class SearchMinInRotated {
    public static int findMin(int[] nums) {
        int low=0;
        int high=nums.length-1;
        int smallest = nums[low];
        while(low<=high){
            int mid =(low+high)/2;
            if(nums[low]<=nums[mid] && nums[mid]<=nums[high]){
                return smallest;
            }else if(nums[low]<=nums[mid]){
                low=mid+1;
                smallest=Math.min(smallest,nums[low]);
            }else if(nums[mid]<=nums[high]){
                if(nums[mid-1]>nums[mid]){
                    return nums[mid];
                }else{
                    high=mid-1;
                }
            }
        }
        return smallest;
    }
}
