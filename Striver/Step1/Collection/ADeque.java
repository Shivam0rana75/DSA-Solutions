package Striver.Step1.Collection;
import java.util.*;
public class ADeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.offer(45);
        ad.offerFirst(65);
        ad.offerLast(109);
        ad.offerLast(109000);
        ad.offerLast(10900);
        ad.offerLast(1090);

        System.out.println(ad);

        System.out.println(ad.peek());
        System.out.println(ad.peekFirst());
        System.out.println(ad.peekLast());

        System.out.println(ad.poll());
        System.out.println(ad);
        System.out.println(ad.pollFirst());
        System.out.println(ad);
        System.out.println(ad.pollLast());
        System.out.println(ad);

    }
}
