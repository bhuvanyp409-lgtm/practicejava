class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class prac1d13 {
    public static void main(String[] args){
    Node first=new Node(5);
    Node second=new Node(15);
    Node third=new Node(25);

    first.next=second;
    second.next=third;

    System.out.println(third.data);
    }

}
