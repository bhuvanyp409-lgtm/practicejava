import java.util.Iterator;
import java.util.ArrayList;
public class prac2day15 {
    public static void main(String []args){
        ArrayList<Integer>numbers=new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);
        numbers.add(20);

        Iterator<Integer>it=numbers.iterator();
        while(it.hasNext()){
            int num=it.next();
            if(num==20){
                it.remove();
            }
        }
        System.out.println(numbers);
    }

}
