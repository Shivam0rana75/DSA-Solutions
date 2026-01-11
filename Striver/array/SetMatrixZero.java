package Striver.array;
import java.util.*;
public class SetMatrixZero {
    public static void main(String []args){
        int [][] matrix =  {{0,1,2,0},{3,4,5,2},{1,3,1,5}};
        int[][]result = Set(matrix);
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + ",");
            } 
            System.out.println();
        }
    }
    static int [][] Set(int [][] matrix){
        HashSet<Integer> row=new HashSet<>();
        HashSet<Integer> column=new HashSet<>();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j]==0){
                    row.add(i);
                    column.add(j);
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(row.contains(i) || column.contains(j)){
                    matrix[i][j]=0;
                }
                
            }
        }
        
        return matrix;
    }
}
