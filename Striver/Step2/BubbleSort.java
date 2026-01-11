package Striver.Step2;
import java.util.*;
public class BubbleSort {
    public static void main(String[] args) {
        int [] arr = {12,45,10,2,6,30,254,1,24,3,4,9,12};
        System.out.println(Arrays.toString(Bubble(arr)));
    }
    static int [] Bubble(int [] arr){
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                }
            }
            
        }
        return arr;
    }
}
