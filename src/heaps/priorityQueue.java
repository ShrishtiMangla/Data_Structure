package heaps;

import java.util.Comparator;
import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(7);
        pq.add(5);
        pq.add(9);
        pq.add(-77);
        while(!pq.isEmpty()) {
            System.out.println(
                    pq.peek()
        );
            pq.remove();
        }
    }
}
