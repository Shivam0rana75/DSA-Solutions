package Striver.Recursion;

public class NtoOne {
    public static void main(String[] args) {
        PrintNTO(10);
    }
    static void PrintNTO(int x){
        if(x<1){
            return;
        }
        System.out.println(x);
        PrintNTO(x-1);
    }
}
