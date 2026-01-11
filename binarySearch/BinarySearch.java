package binarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        char [] arr = {'a' , 'b' , 'c' ,'e', 'j' , 'l' , 'z'};
        
        char ans = BSearch(arr, 'd');
        System.out.println(ans);
    }
    static char BSearch(char [] arr, char target){
            int start = 0;
            int end = arr.length-1;
            while(start<=end){
                int mid = (start + end)/2;
                 if(target < arr[mid]){
                    end = mid-1;
                 } else if (target > arr[mid]){
                    start = mid+1;
                 } 
            }
            
            return arr[start % arr.length];
        
        }
}
