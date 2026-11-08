import java.security.PublicKey;

class Nod{
        int data;
        Nod next;
        Nod(int data){
            this.data=data;
            this.next=null;
        }
        }
public class prac3day13 {
    public static void main(String[] args){
        Nod first=new Nod(10);
        Nod second=new Nod(20);
        Nod third=new Nod(30);

        first.next=second;
        second.next=third;
        Nod head=first;

        Nod newnode=new Nod(40);
        Nod current=head;
        while(current.next!=null){
            current=current.next;
        }
        current.next=newnode;

        current=head;

        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }

    }
}
