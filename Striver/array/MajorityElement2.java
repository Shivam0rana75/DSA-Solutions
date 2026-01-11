package Striver.array;
import java.util.*;
public class MajorityElement2 {
    public static void main(String[] args) {
        int [] nums = {1,2,3,1,1,1,1,1};
        System.out.println(Majority(nums));
    }
    static List<Integer> Majority(int []nums){
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> m=new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(!m.containsKey(nums[i])){
                m.put(nums[i],1);
            }else{
                m.put(nums[i],m.get(nums[i])+1);
            }
        }
        for(Map.Entry<Integer,Integer> entry : m.entrySet()){
            if(entry.getValue()>=nums.length/3){
                ans.add(entry.getKey());
            }

        }
        return ans;
    }
}
