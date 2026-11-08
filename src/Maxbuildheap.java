import java.util.Arrays;

public class Maxbuildheap {
    public static void build(int[] heap,int n){
        for(int i=n/2-1;i>=0;i--){
                heapifydown(heap,n,i);
            }
    }
    public static void heapifydown(int[]heap,int size,int index){
        while (true){
            int largest=index;
            int left=index*2+1;
            int right=index*2+2;

            if(left<size &&heap[left]>heap[largest]){
                largest=left;
            }
            if(right<size &&heap[right]>heap[largest]){
                largest=right;
            }
            if(largest!=index){
                int temp=heap[index];
                heap[index]=heap[largest];
                heap[largest]=temp;

                index=largest;

            }else {
                break;
            }
        }
    }
    public static void main(String[] args){
        int[]heap={12,5,20,9,15,3,25,10,6};
        int n= heap.length;

        build(heap,n);
        System.out.println(Arrays.toString(heap));
    }
}
