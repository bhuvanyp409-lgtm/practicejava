import java.util.LinkedHashMap;
public class prac1day15 {
    public static void main(String[] args){
        LinkedHashMap<Integer,String> set=new LinkedHashMap<>();
        set.put(101,"bhuvan");
        set.put(102,"Yashu");
        set.put(103,"Smitha");
        if(set.containsKey(101)){
            System.out.println("found");
        }
        System.out.println(set.get(101));
    }
}
