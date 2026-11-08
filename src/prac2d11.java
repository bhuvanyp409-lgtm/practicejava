import java.util.Deque;
import java.util.ArrayDeque;
public class prac2d11 {
    public static void main(String[] args){
        Deque<Integer>queue=new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.pop();
        System.out.println(queue.peek());
        System.out.println(queue.size());

    }
}
