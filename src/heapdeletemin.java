public class heapdeletemin {
    public static  int deleteMin(int[] heap,int[]size){
        if(size[0]==0){
            return -1;
        }
        int min=heap[0];

        heap[0]=heap[size[0]-1];
        size[0]--;

        if(size[0]>0){
            heapifydown(heap,size,0);
        }
        return min;
    }
    public static  void heapifydown(int[] heap,int[]size,int index){
        while(true){
            int smallest=index;
            int left=2*index+1;
            int right=2*index+2;

            if(left<size[0] && heap[left]<heap[smallest]) {
                smallest = left;
            }
            if (right < size[0] && heap[right]<heap[smallest]){
                smallest=right;
            }

            if(index!=smallest){
                int temp=heap[index];
                heap[index]=heap[smallest];
                heap[smallest]=temp;

                index=smallest;
            }
            else {
                break;
            }
        }
    }
    public static void main(String[] args){
        int [] heap=new int[20];
        int []size={5};
        heap[0]=5;
        heap[1]=10;
        heap[2]=30;
        heap[3]=20;
        heap[4]=15;

        for(int i=0;i<size[0];i++){
            System.out.println(heap[i]);
        }
        int deleted =deleteMin(heap,size);
        System.out.println(deleted);

        System.out.println("after delted");
        for (int i=0;i<size[0];i++){
            System.out.println(heap[i]);

        }
    }
}
