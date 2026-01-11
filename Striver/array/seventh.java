package Striver.array;

public class seventh {
    public static void main(String[] args) {
        int [] arr = {9,6,4,2,3,5,7,0,1};
        System.out.println(check(arr));
    }
    static int check(int [] nums){
        int sum = (nums.length * (nums.length+1))/2;
        for(int i = 0 ; i<nums.length ; i++){
            sum-=nums[i];
        }
        return sum;
    }
}
