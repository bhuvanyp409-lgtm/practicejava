class Nodee{
    int data;
    Nodee next;
    Nodee(int data){
        this.data=data;
        this.next=null;
    }
}
public class prac2day13 {
    public static void main(String[] args){
        Node first=new Node(10);
        Node second=new Node(20);
        Node third=new Node(30);

        first.next=second;
        second.next=third;

        Node head=first;

        Node newnode=new Node(5);
        newnode.next=head;
        head=newnode;



        Node current=head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
