public class kthlargestday19 {
    public static  int kthlargest(int[] arr, int k) {
        int[] heap = new int[k];
        int size = 0;
        if (k > arr.length) {
            throw new IllegalArgumentException("invalid");
        }
        for (int i = 0; i < k; i++) {
            int current = size;
            size++;
            heap[current] = arr[i];

            while (current > 0) {
                int parent = (current - 1) / 2;

                if (heap[current] < heap[parent]) {
                    int temp = heap[current];
                    heap[current] = heap[parent];
                    heap[parent] = temp;

                    current = parent;
                } else {
                    break;
                }

            }
        }
        for (int i = k; i < arr.length; i++) {
            if (arr[i] > heap[0]) {
                heap[0] = arr[i];

                int current = 0;
                while (true) {
                    int left = 2 * current + 1;
                    int right = 2 * current + 2;

                    int smallest = current;
                    if (left < size && heap[left] < heap[smallest]) {
                        smallest = left;
                    }
                    if (right < size && heap[right] < heap[smallest]) {
                        smallest = right;
                    }
                    if (current == smallest) {
                        break;
                    }
                    int temp = heap[current];
                    heap[current] = heap[smallest];
                    heap[smallest] = temp;
                    current = smallest;
                }
            }
        }
        return heap[0];
    }
    public static void main(String[] args){
        int [] arr={7,10,4,3,20,15};
        int k=3;

        System.out.println(kthlargest(arr,k));
    }

}
