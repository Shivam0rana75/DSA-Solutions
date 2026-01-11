public class FandS {
    public static int floor(int []nums , int x){
        int low=0;
        int high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>x){
                high=mid-1;
            }else if(nums[mid]<=x){
                ans=mid;
                low=mid+1;
            }
        }
        return ans;
     }
     public static int Ciel(int [] nums, int x){
        int low=0;
        int high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=x){
                ans=mid;
                high=mid-1;
            }else if(nums[mid]<x){
                low=mid+1;
            }
        }
        return ans;
     }
    public static void main(String[] args) {
        int [] nums ={3, 4, 4, 7, 8, 10};
        int target = 5;
        int f=floor(nums, target);
        int c=Ciel(nums, target);
        System.out.println("Floor index: " + f);
        System.out.println("Ciel index: " + c);
    }
}
