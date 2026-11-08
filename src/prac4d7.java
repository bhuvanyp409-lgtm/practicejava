import java.util.ArrayList;

public class prac4d7 {
    public static void main(String[] args){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(0,10);
        list.add(1,20);
        list.add(2,30);
        list.set(1,50);
        list.add(3,40);
        System.out.println(list);
        System.out.println(list.size());

    }
}
