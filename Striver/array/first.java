package Striver.array;
public class first {
    public static void main(String[] args) {
        int [] nums = {3, 3, 6, 1,45,45,4555,4587,1,120,4,6,98,45};
        System.out.println(largest(nums));
    }
    static int largest(int[] arr){
        for (int i = 1; i < arr.length; i++) {
            if(arr[i-1]>arr[i]){
                int temp = arr[i-1];
                arr[i]=arr[i-1];
                arr[i-1]=temp;
            }
        }
        return arr[arr.length-1];

    }
}
