package Striver.array;

public class Stock2 {
    public static void main(String[] args) {
        int  [] arr ={1,2,3,4,5};
        System.out.println(maxProfit(arr));
    }
    static int maxProfit(int [] arr){
        int min=Integer.MAX_VALUE;
        int max=0;
        int profit = 0;
        for (int i = 0; i < arr.length; i++) {      
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min = arr[i];
                max=0;
            }
            if(max>min){
                profit+=max-min;
                max=0;
                min=Integer.MAX_VALUE;
            }
            
        }
        return profit;
    }
}
