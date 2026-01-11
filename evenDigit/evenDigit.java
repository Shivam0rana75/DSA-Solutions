package evenDigit;

public class evenDigit {
    public static void main(String[] args) {
        int [][] arr ={{1,2,3} , {3,2,1} , {10,15,75}}; 

        System.out.println("Wealthiest person has : " + checkForWealth(arr));
    }
    static int  checkForWealth(int [][] arr){
        int [] wealth = new int[arr.length];
        for (int row = 0; row < arr.length; row++) {
                for (int col = 0; col < arr[row].length; col++) {
                    wealth[row] += arr[row][col];
                }
            }
        
        return checkForRichest(wealth);
    }

    static int checkForRichest(int [] arr){
        int max=0;
        for (int i = 0; i < arr.length; i++) {
            if(max<arr[i]){
                max=arr[i];
            }
        }
        return max;
    }
}
