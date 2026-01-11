package Striver.Step2;
import java.util.*;
public class SelectionSort {
    public static void main(String[] args) {
        int [] arr = {12,45,10,2,6,30,254,1,24,3,4,9,12};
        System.out.println(Arrays.toString(Sort(arr)));
    }
    static int [] Sort(int [] arr){
        
        for(int i = 0 ; i<arr.length ; i++){
            int min = i;
                for(int j = i ; j<arr.length;j++){
                    if(arr[min] > arr[j]){
                        min = j;
                    }
                }
            int temp = arr[min];
            arr[min] =arr[i];
            arr[i]=temp; 
            
        }
        return arr;
    }
}
