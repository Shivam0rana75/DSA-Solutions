package Striver;

public class Armstrong {
    public static void main(String[] args) {
        System.out.println(Arm(9474));
    }
    static boolean Arm(int x){
        int rem=0;
        int original =x;
        int power = String.valueOf(x).length();
        while(Math.abs(x)>0){
            rem = rem + (int) Math.pow(x%10, power);
            x=x/10;
        }
       
        if(original==rem){
            return true;
        }
        return false;
    }
}
