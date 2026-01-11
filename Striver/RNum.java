package Striver;

public class RNum {
    public static void main(String[] args) {
        System.out.println(reverse(45));
    }
    static int reverse(int x){
        int ans=0;

        while(Math.abs(x)>0){
            ans = (ans*10)+(x%10);
            x=x/10;
        }

       return ans;
    }
}
