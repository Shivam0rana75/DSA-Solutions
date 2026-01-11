package Striver;
public class Count {
    public static void main(String[] args) {
        System.out.println(countDigit(100042));
    }
    static int countDigit(int n){
        int c=1;
        while((n/10)>0){
            n=n/10;
            c++;
        }

        return c;
    }
}
