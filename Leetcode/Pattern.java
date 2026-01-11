package Leetcode;

public class Pattern {
    public static void main(String[] args) {
        AlphaCrown(7);
    }
    public static void nCrown(int n) {
        for(int i =1 ; i<=n ; i++){
            for(int j =1 ; j<=i ; j++){
                System.out.print(j);
            }
            for(int space = 1 ; space <=(2*n)-(2*i) ;space++){
                System.out.print(" ");
            }
            for(int reverse =i ; reverse>=1 ; reverse--){
                System.out.print(reverse);
            }
            System.out.println();
        }
    }

    public static void Count(int n){
        int count=0;
        for(int i = 1 ; i<= n ;i++){
            for(int j =1 ; j<=i ; j++){
                count++;
                System.out.print(count + " ");
            }
            System.out.println();
        }
    }

    public static void AlphaCrown(int n){
        char Ch = 'A';
        for(int i = 1 ; i<=n ; i++){
            for(int j =1 ; j<=i ; j++){
                System.out.print(Ch);
                Ch++;
            }
            
            System.out.println();
        }
    }
}
