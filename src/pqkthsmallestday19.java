import java.util.Collections;
import java.util.PriorityQueue;

public class pqkthsmallestday19 {
    public static int kthsmallest(int[]arr,int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < arr.length;i++){
            pq.offer(arr[i]);

            if(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();


        }

    public static void main(String[] args){
        int[]arr={7,4,9,2,15,6,12};
        int k=3;
        System.out.println(kthsmallest(arr,k));
    }
}
