package Striver.Recursion;

public class First {
    public static void main(String[] args) {
        PrintName("Shivam", 5);
    }
    static void PrintName( String s , int nTimes){
        if(nTimes ==0){
            return;
        }
        System.out.println(s);
        PrintName(s, nTimes-1);
    }
}
