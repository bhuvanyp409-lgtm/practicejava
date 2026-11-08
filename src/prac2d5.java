import java.util.HashMap;
public class prac2d5 {
    public static void main(String[] args){
        int[] arr={4,2,4,7,2,4,7};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
            map.getOrDefault(num,0);
        }
        System.out.println(map);
    }
}
