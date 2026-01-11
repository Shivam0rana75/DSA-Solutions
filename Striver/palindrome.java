package Striver;

public class palindrome {
    public static void main(String[] args) {
        System.out.println(isPalindrome(-121));
    }
    static boolean isPalindrome(int x) {
        int rev=0;
        int original = x;
        if(x<0){
            return false;
        }
        
        while(Math.abs(x)>0){
            rev = (rev*10) + (x%10);
            x=x/10;
           
        }
        if(rev==original){
            
            return true;
            
        }
        return false;
    }
}
