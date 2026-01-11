package Striver.array;
import java.util.*;
public class ReArrangeArray {
    public static void main(String[] args) {
        int [] arr = {3,1,-2,-5,2,-4};
        System.out.println(Arrays.toString(arrange(arr)));
    }
    static int [] arrange(int [] arr){
        int [] pos = new int[arr.length/2];
        int [] neg = new int[arr.length/2];
        int count1=0;
        int count2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=0){
                pos[count1]=arr[i];
                count1++;
            }else{
                neg[count2]=arr[i];
                count2++;
            }
        }
        count1=0;
        for (int i = 0; i < arr.length; i++) {
            if(i%2==0){
                arr[i]=pos[count1];
            }else{
                arr[i]=neg[count1];
                count1++;
            }
        }

        return arr;
    }
    
}
