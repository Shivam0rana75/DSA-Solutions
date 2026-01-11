package Striver.Recursion;
import java.util.*;
public class ReverseArray {
    public static void main(String[] args) {
        int [] arr ={1,2,3,4,5 , 42 ,5785,753214};
        Reverse(arr);
    }
    static void Reverse(int [] x){
        Reverse(x , 0 , x.length-1 );
    }
    static void Reverse(int [] x , int l , int r){
        int temp;
        if(l==r || l>r){
            System.out.println(Arrays.toString(x));
            return;
            
        }
        temp = x[l];
        x[l]=x[r];
        x[r]=temp;
        l++;
        r--;
        Reverse(x , l , r);
    }
    
}
