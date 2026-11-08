public class prac2day14 {
    public static void main(String[] args){
        NodeDB first=new NodeDB(10);
        NodeDB second=new NodeDB(20);
        NodeDB third=new NodeDB(30);//delted node
        NodeDB fourth=new NodeDB(40);

        first.next=second;

        second.next=fourth;
        NodeDB current=first;
        while (current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
