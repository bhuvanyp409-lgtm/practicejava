import java.nio.charset.StandardCharsets;

class NodeDB{
    int data;
    NodeDB prev;
    NodeDB next;
    NodeDB(int data){
        this.data=data;
        this.prev= null;
        this.next=null;
    }
}

public class prac1day14 {
    public static void main(String[] args){
        NodeDB first=new NodeDB(10);
        NodeDB second=new NodeDB(20);
        NodeDB third=new NodeDB(30);

        first.next=second;
        second.next=third;

        NodeDB newnode=new NodeDB(15);

        newnode.prev=first;
        newnode.next=second;
        first.next.prev=newnode;
        first.next=newnode;

        NodeDB current=first;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }



    }



}
