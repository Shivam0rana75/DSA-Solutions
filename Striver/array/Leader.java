package Striver.array;
import java.util.*;
public class Leader {
    public static void main(String[] args) {
        int [] arr = {-3, 4, 5, 1, -4, -5};
        System.out.println(Arrays.toString(led(arr)));
    }
    static int [] led(int [] arr){
        int []ans = new int[arr.length]; 
        int count=0;
        int max = Integer.MIN_VALUE;
        for (int i = arr.length-1; i >=0; i--) {
            if(arr[i]>max){
                ans[count]=arr[i];
                max=arr[i];
                count++;
            }
        }
        int [] realans = new int[count];
        for (int i = 0; i < realans.length; i++) {
            realans[i]=ans[count-1];
            count--;
        }
        return realans;
    }
}
