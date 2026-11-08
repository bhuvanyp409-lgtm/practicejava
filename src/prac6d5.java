import java.util.HashSet;
public class prac6d5 {
    public static void main(String[] args){
        int[] arr={3,8,4,3,7,8,9};
        HashSet<Integer>set=new HashSet<>();
        for(int num:arr){
            if(set.contains(num)){
                System.out.println(num);
                break;
            }
            set.add(num);
        }
    }
}
