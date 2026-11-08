class Nodde{
    int data;
    Nodde next;
    Nodde(int data){
        this.data=data;
        this.next=null;
    }
}
//REVERSING NODE:❤️😂uuuuuu
public class prac7day13 {
    public static void main (String[] args){
        Nodde head=new Nodde(10);
        head.next=new Nodde(20);
        head.next.next=new Nodde(30);

        Nodde perivous=null;
        Nodde current=head;
        Nodde next=null;

        while(current!=null){
            next=current.next;

            current.next=perivous;

            perivous=current;

            current=next;
        }
        head=perivous;

        Nodde elments=head;
        while (elments!=null){
            System.out.println(elments.data);
            elments=elments.next;
        }
    }
}
