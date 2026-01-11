package Striver.array;

public class eight {
    public static void main(String[] args) {
        int [] arr = {1,1,0,1,1,1,1,1,1,0,0,0,0,0,0,1,1,1,1,1,1,1,1};
        System.out.println(max(arr));
    }
    static int max (int [] nums){
        int sum =0;
        int maxsum=0;
        for(int i = 0 ; i<nums.length ; i++){
            if(nums[i]==1){
                sum+=1;
                
            }else if(nums[i]==0){
                maxsum=Math.max(maxsum , sum);
                sum=0;
            }
            maxsum=Math.max(maxsum , sum);
        }
        return  Math.max(maxsum, sum);
    }
}
