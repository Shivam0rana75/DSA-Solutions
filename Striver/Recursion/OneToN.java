package Striver.Recursion;

public class OneToN {
    public static void main(String[] args) {
        PrintN(1, 5);
    }
    static void PrintN(int i ,int n ){
        if(i>n){
            return ;
        }
        System.out.println(i);
        PrintN(i+1, n);
    }
}
