package Striver.Step1.Collection;
import java.util.*;
public class Pqueue {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(45);
        pq.offer(35);
        pq.offer(25);
        pq.offer(95);
        pq.offer(65);
        pq.offer(455);
        System.out.println(pq);

        pq.poll();
        System.out.println(pq);

        System.out.println(pq.peek());
    }
}
