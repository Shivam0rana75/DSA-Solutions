package Striver.array;
import java.util.Arrays;
public class secons {
    public static void main(String[] args) {
        int [] nums = {8,8, 7, 6, 5,10,45,97};
        System.out.println(secondLargest(nums));
    }
     public static int secondLargest(int[] arr) {
        Arrays.sort(arr);
        int max = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < max) {
                return arr[i];
            }
        }
        return -1;
    }
}