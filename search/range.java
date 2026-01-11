import java.util.*;
public class range {
    public static void main(String[] args) {
        int [][] arr = {
            {1,2,3,4,5},
            {6,7,8,9,10,11},
            {12,13},
            {14,15,16,17}
        };

        int target = 12;
        int [] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
        
    }

    static int [] search(int [][] arr , int target){
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0 ; j< arr[i].length ; j++){
                if(arr[i][j]==target){
                    return new int []{i,j};
                }
            }
        }
        return new int []{-1,-1};
    }

    static int max (int [][] arr ){
        int max = arr[0][0];
        for (int col = 0; col < arr.length; col++) {
            for (int row = 0; row < arr[col].length; row++) {
                if(max < arr[col][row]){
                    max=arr[col][row];
                }
            }
        }
        return max;
    }

}
