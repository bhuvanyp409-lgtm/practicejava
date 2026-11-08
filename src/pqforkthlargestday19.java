import java.util.PriorityQueue;

public class pqforkthlargestday19 {
    public static int kthlargest(int[]arr,int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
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
        System.out.println(kthlargest(arr,k));
    }
}
