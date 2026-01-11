package Striver.array;
import java.util.*;
public class PascalTriangle {
    public static void main(String[] args) {
        int [][] res = Triangle(5);
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res[i].length; j++) {
                System.out.print(res[i][j]+",");
            }
            System.out.println();
        }
    }
    static int [][] Triangle (int num){
         int [][] result = new int[num][];

        for (int i = 0; i < num; i++) {
            int []row = new int[i+1];
            for (int j = 0; j < row.length; j++) {
                if(i==0||i==1){
                    row[j]=1;
                }else if(j-1<0 || j>=result[i-1].length){
                    row[j]=1;
                }else{
                    row[j]=result[i-1][j-1] + result[i-1][j];
                }
            }   
            result[i]=row; 
        }
        return result;
    }
}
