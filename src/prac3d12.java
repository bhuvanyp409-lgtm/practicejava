import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public class prac3d12 {
    public static void main(String[]args){
        ArrayList<Integer>numbers=new ArrayList<>(Arrays.asList(10,20,30,40,50));
        Iterator<Integer>it= numbers.iterator();
        while(it.hasNext()){
            int num= it.next();

            if(num>25){
                it.remove();
            }
        }
        System.out.println(numbers);
    }

}
