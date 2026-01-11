package Striver.Recursion;

public class SumOfFirstN {
    public static void main(String[] args) {
        Sum(100); 
    }


    static void Sum(int x) {
        Sum(x, 0); 
    }

    static void Sum(int x, int s) {
        if (x < 1) {
            return;
        }
        s = s + x;
        System.out.println(s);
        Sum(x - 1, s);
    }
}