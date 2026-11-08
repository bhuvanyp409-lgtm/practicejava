import java.util.Collections;
import java.util.PriorityQueue;

public class prioritymaxheapday19 {
    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(5);
        pq.offer(20);

        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.peek());
        System.out.println(pq.size());


    }

}
