package Striver.array;
import java.util.*;
public class SpiralMatrix {
    public static void main(String[] args) {
        
    }
    static List<Integer> Spiral(int [][]arr){
        List<Integer> l=new ArrayList<>();
        int row=arr.length;
        int column=arr[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                
                l.add(arr[i][j]);
                
            }
        }
    }
}
