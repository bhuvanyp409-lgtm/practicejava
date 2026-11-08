class No{
    int data;
    No next;
    No(int data){
        this.data=data;
        this.next=null;
    }
}
public class prac4day13 {
    public static void main(String[] args){
        No first=new No(10);
        No second=new No(20);
        No third=new No(30);

        first.next=second;
        second.next=third;
        No head=first;

        head=head.next;//deleteing node directly


        No current=head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
