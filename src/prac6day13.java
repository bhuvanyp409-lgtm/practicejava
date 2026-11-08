class Noode{
    int data;
    Noode next;
    Noode(int data){
        this.data=data;
        this.next=null;
    }
}
public class prac6day13 {
    public static void main(String[] args){
        Noode first=new Noode(10);
        Noode second=new Noode(20);
        Noode third=new Noode(30);
        Noode fourth=new Noode(40);
        first.next=second;
        second.next=third;
        third.next=fourth;
        Noode head=first;

        if(head==null){

        } else if (head.next==null) {
            head=null;
        }else {
            Noode current=head;
            while (current.next.data!=30){
                current=current.next;
            }
            current.next=current.next.next;
        }

        Noode current=head;
        while (current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }

}
