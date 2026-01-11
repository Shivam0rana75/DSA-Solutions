package Striver.array;
import java.util.*;
public class third {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7};
        System.out.println(Arrays.toString(rotate(arr , 3)));
    }

    static boolean check(int [] arr){
        int [] Sorted = sort(arr);
        for (int i = 0; i < Sorted.length; i++) {
                int [] rotated =  rotate(arr , i);
                if(Sorted == rotated){
                    return true;
                }
            }
        return false;
    }
    
    static int [] sort(int [] arr){
        int [] temp = arr;
        System.out.println(Arrays.toString(temp));
        Arrays.sort(arr);
        int [] ans =arr;
        System.out.println(Arrays.toString(ans));
        arr=temp;
        System.out.println(Arrays.toString(arr));
        return ans;
    }

    static int [] rotate(int [] arr , int n){
        if(n==0){
            return arr;
        }
        int [] ans = new int[arr.length];
        int count = 0;
        for(int i = 0 ; i<arr.length ; i++){
            
            if(i+n < arr.length){
                ans[i] = arr[i+n];
            }else{
                ans[i] = arr[count];
                count++;
            }
            
        }
        return ans;
    }



}
