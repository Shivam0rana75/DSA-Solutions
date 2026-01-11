package Striver.Step1.Collection;
import java.util.*;
public class Alist {
    public static void main(String[] args) {
        ArrayList <Integer> StudentName = new ArrayList<>();
        StudentName.add(1);
        System.out.println(StudentName);
        StudentName.add(1 , 100);
        System.out.println(StudentName);
        System.out.println(StudentName.get(1));
         StudentName.add(1 , 1000);
         StudentName.add(1 , 10000);
         StudentName.remove(Integer.valueOf(1000));
         System.out.println(StudentName);
    }
    
    
}
