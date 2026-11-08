


public class heapinsertday18 {
     static void insert(int[] heap,int[] size,int value){
        if (size[0]==heap.length){
            return;
        }
        int index=size[0];
        heap[index]=value;
        size[0]++;

        while(index>0){
            int parent=(index-1)/2;

            if(heap[index]<heap[parent]){
                int temp=heap[index];
                heap[index]=heap[parent];
                heap[parent]=temp;

                index=parent;
            }else {
                break;
            }
        }
    }
    public static void main (String[] args){
        int[] heap=new int[20];
        int[] size={0};
        insert(heap,size,20);
        insert(heap,size,10);
        insert(heap,size,30);
        insert(heap,size,5);
        insert(heap,size,15);
        insert(heap,size,2);
        insert(heap,size,40);

        for(int i=0;i<size[0];i++){
            System.out.println(heap[i]);
        }

    }

}
