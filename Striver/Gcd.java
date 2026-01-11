package Striver;

public class Gcd {
    public static void main(String[] args) {
        System.out.println(GCD(39, 5));
    }
    static int GCD(int n1, int n2){
        int ans=1;
        int min;
        if(n1>n2){
            min = n2;
        }else{
            min=n1;
        }
        for(int i=1 ; i<=min ; i++){
            if((n1 % i ==0) && (n2%i==0)){
                ans = i;
            }
        }
        return ans;
    }
}
