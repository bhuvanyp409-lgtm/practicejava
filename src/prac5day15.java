import java.util.ArrayList;
import java.util.Iterator;

public class prac5day15 {
    public static void main(String[] args){
        ArrayList<Integer>num=new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);
        num.add(60);

        Iterator<Integer> it= num.iterator();

        while(it.hasNext()){
            int even=it.next();

            if(even%2==0){
                it.remove();
            }
        }
        System.out.println(num);
    }
}
