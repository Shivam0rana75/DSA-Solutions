package Striver.array;
import java.util.*;
public class merge {
    public static void main(String[] args) {
        int [][]arr ={{1,3},{2,6},{8,10},{15,18}};
        int[][]result = mergeed(arr);
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j]+",");
            }
            System.out.println();
        }
    }
    static int [][]mergeed(int [][]intervals){
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[1]));

        for (int i = 1; i < intervals.length; i++) {
            for (int j = 0; j < 2; j++) {
                
            }
        }
    }
}
