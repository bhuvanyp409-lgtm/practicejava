import java.util.HashMap;
public class prac1d12 {
    public static void main(String[] args){
        int[] arr={2,3,2,5,3,2};
        HashMap<Integer,Integer> frequency=new HashMap<>();
        for(int num:arr){
            frequency.put(num,frequency.getOrDefault(num,0)+1);
        }
        System.out.println(frequency);
    }
}
