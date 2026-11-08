public class DeleteMax {
    public static int deletemax(int[]heap,int[]size){
        if(size[0]== 0){
            return -1;
        }
        int max=heap[0];

        heap[0]=heap[size[0]-1];
        size[0]--;

        if(size[0]>0){
            heapifydown(heap,size,0);
        }
        return max;
    }
    public static void heapifydown(int[]heap,int[]size,int index){
        while (true){
            int largest=index;
            int left=2*index+1;
            int right=2*index+2;

            if(left<size[0]&& heap[left]>heap[largest]){
                largest=left;
            }
            if(right<size[0]&& heap[right]>heap[largest]){
                largest=right;
            }
            if (largest!=index){
                int temp=heap[index];
                heap[index]=heap[largest];
                heap[largest]=temp;
                index=largest;
            }
            else{
                break;
            }
        }
    }
    public static void main(String[]args){
        int[] heap=new int[20];
        int[]size={6};

        heap[0]=70;
        heap[1]=30;
        heap[2]=50;
        heap[3]=10;
        heap[4]=20;
        heap[5]=40;

        for(int i=0;i<size[0];i++){
            System.out.println(heap[i]);
        }
        System.out.println("deleted");
        int deleted=deletemax(heap,size);
        System.out.println(deleted);

        for (int i=0;i<size[0];i++){
            System.out.println(heap[i]);
        }
    }

}
