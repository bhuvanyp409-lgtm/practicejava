class NodeCL{
    int data;
    NodeCL next;
    NodeCL(int data){
        this.data=data;
        this.next=null;
    }
}

public class prac3day14 {
    public static void main(String[]args ){
        NodeCL first=new NodeCL(10);
        NodeCL second=new NodeCL(20);
        NodeCL third=new NodeCL(30);

        first.next=second;
        second.next=third;

        NodeCL newnode=new NodeCL(40);
        third.next=newnode;
        newnode.next=first;

        first=first.next;
        newnode.next=first;

        NodeCL current=first;
        do{
            System.out.println(current.data);
            current=current.next;
        }while (current!=first);
    }


}
