import java.util.Arrays;

public class buildminheap {
    public static  void heapifydown(int[] heap,int size,int index) {
        while (true) {
            int smallest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < size && heap[left] < heap[smallest]) {
                smallest = left;
            }
            if (right < size && heap[right] < heap[smallest]) {
                smallest = right;
            }

            if (index != smallest) {
                int temp = heap[index];
                heap[index] = heap[smallest];
                heap[smallest] = temp;

                index = smallest;
            } else {
                break;
            }
        }
    }
    public static void build(int[]heap,int n){
        for(int i=n/2-1;i>=0;i--){
            heapifydown(heap,n,i);
        }
    }
    public static void main(String[] args){
        int[]heap={9,4,7,1,6,2};
        int n= heap.length;
        build(heap,n);

        System.out.println(Arrays.toString(heap));
    }
}
