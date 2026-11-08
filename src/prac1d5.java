import java.util.HashSet;
public class prac1d5 {
    public static void main(String[] args){
        int[] arr={5,2,8,5,3,2};
        HashSet<Integer>set=new HashSet<>();
        for(int num:arr){
            if (set.contains(num)){
                System.out.println("first duplicate iss"+num);
                break;
            }
            set.add(num);
        }

    }
}
