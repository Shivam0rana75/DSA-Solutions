package Striver.array;
import java.util.*;
public class MajorityElement {
    public static void main(String[] args) {
        int [] arr ={2,2,1,1,1,2,2};
        System.out.println(majority(arr));
    }
    static int majority(int [] arr){
        HashMap<Integer,Integer>h=new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if(!h.containsKey(arr[i])){
                h.put(arr[i],1);
            }else if(h.containsKey(arr[i])){
                h.put(arr[i],h.get(arr[i])+1);
            }
        }
        int maxKey = -1;
        int maxValue = Integer.MIN_VALUE;

        for (Map.Entry<Integer, Integer> entry : h.entrySet()) {
            if (entry.getValue() > maxValue) {
                 maxValue = entry.getValue();
                 maxKey = entry.getKey();
                }
        }
        return maxKey;
    }
}
