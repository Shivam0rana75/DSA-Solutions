package Striver;

public class Prime {
    public static void main(String[] args) {
        System.out.println(Check(101));
        
    }
   static boolean Check(int n) {
    if (n <= 1) return false;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) return false;
    }
    return true;
}

}
