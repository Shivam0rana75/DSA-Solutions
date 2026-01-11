package Striver.array;
import java.util.*;
public class LongestSubSequence {
    public static void main(String[] args) {
        int [] arr={0,3,7,2,5,8,4,6,0,1};
        System.out.println(sequence(arr));
    }
    static int sequence(int [] arr){
       if(arr.length==0){
        return 0;
       }
       int longest =0;
       HashSet<Integer> set = new HashSet<>();
       for (int i = 0; i < arr.length; i++) {
        set.add(arr[i]);
       }
       
       for(int num: set){
        if(!set.contains(num-1)){
            int currentNum=num;
            int streak = 1;

            while(set.contains(currentNum+1)){
                currentNum++;
                streak++;
            }
            longest = Math.max(longest,streak);
        }
       }
       return longest;
    }
}
