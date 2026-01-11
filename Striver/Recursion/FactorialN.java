package Striver.Recursion;

public class FactorialN {
    public static void main(String[] args) {
        Factorial(10);
    }
    static void Factorial(int n){
        Factorial(n,1);
    }
    static void Factorial(int n ,int mul ){
        if(n<=1){
            System.out.println(mul);
            return;
        }
        mul*=n;
        Factorial(n-1,mul);
    }

}
