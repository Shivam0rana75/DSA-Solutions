package Striver.array;
import java.util.*;
public class fourth {
    public static void main(String[] args) {
        int [] arr = {-1,-100,3,99,1,2,3,4,5,6,7};
        System.out.println(Arrays.toString(kr(arr,1)));
    }

    
    // static int [] rotate(int [] arr){
    //     int store=0;
    //     for (int i = arr.length-1; i >=0; i--) {
    //         if(i==arr.length-1){
    //             store=arr[i];
    //         }
            
    //         if(i==0){
    //             arr[i]=store;
    //             return arr;
    //         }
    //         arr[i]=arr[i-1];
    //     }
    //     return arr;
    // }

    static int [] kr(int [] arr , int k){
        int times = k%arr.length;
        for(int i=1;i<=times;i++){
            
        }
        return arr;
    }
}
