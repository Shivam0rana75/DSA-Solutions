package Striver.array;

public class sixth {
    public static void main(String[] args) {
        int [] nums = {0,1,0,3,12,0,0,0,0,123,1254,12547,10,0,0,0,0,0,123,0};
        zerolast(nums);
    }   
    static void zerolast(int [] nums){
         int j =0;
        for(int i =0;i<nums.length ; i++){
            
            if(nums[i]!=0){
                nums[j]=nums[i];
                j+=1;
                
            }
        }
        for(int z=j;z<nums.length;z++){
            nums[z]=0;
        }
        
    } 
}
