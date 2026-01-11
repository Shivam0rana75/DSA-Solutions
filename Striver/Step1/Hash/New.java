package Striver.Step1.Hash;
import java.util.*;
public class New {
    public static void main(String[] args) {
        int [] arr = {1,1,2,3,5,5,45,8425,8,1,2,3,4,5,6,5};
        int[][] result = Solve(arr);

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
    static int [][] Solve(int [] arr){
       
        HashMap<Integer,Integer> HM = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if(HM.containsKey(arr[i])){
                HM.replace(arr[i], HM.get(arr[i])+1);
            }
            if(!HM.containsKey(arr[i])){
                HM.put(arr[i], 1);
            }
        }
        int [][] ans = new int [HM.size()][2];
        int i=0;
        for (Map.Entry<Integer, Integer> entry : HM.entrySet()) {
        ans[i][0] = entry.getKey();      
        ans[i][1] = entry.getValue();    
        i++;
    }
        return ans;
    }
    
}
