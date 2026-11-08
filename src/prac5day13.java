class Nodeee{
    int data;
    Nodeee next;
    Nodeee(int data){
        this.data=data;
        this.next=null;
    }
}
    public class prac5day13 {
        public static void main(String[] args){
            Nodeee first=new Nodeee(5);
            Nodeee second=new Nodeee(15);

            first.next=second;
            Nodeee head=first;

            if(head==null){

            } else if (head.next==null) {
                head=null;
            }else {
                Nodeee current=head;
                while(current.next.next!=null){
                    current=current.next;
                }
                current.next=null;
            }
            Nodeee current=head;
            while(current!=null){
                System.out.println(current.data);
                current=current.next;
            }
        }
    }


