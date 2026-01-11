package binarySearch;
import java.util.*;
public class firstandlast {
    public static void main(String[] args) {
        int [] nums = {5,7,7,8,8,8,8,8,8,8,10};
        System.out.println(Arrays.toString(index(nums, 8))) ;
        
    }
    static int  search(int [] arr , int target , boolean FindFirstIndex) {
        int  ans = -1;
        int start=0;  
        int end=arr.length-1;
        while (start <= end){
            int mid = (start + end)/2;
            if(target < arr[mid]){
                end = mid-1;
            }else if(target > arr[mid]){
                start = mid+1;
            }else {
                if(FindFirstIndex){
                    ans = mid;
                    end=mid-1;
                }else{
                    ans=mid;
                    start=mid+1;
                }
                
            }
           
        }
        return ans;
    }

    static int [] index (int arr[] , int target ){
        int start = search(arr, target, true);
        int end = search(arr, target, false);
        int [] ans = {start , end};
        return ans;
    }

    
}
    