import java.util.HashSet;
public class prac4d5 {
    public static void main(String[] args){
        int[] arr={2,5,1,3,5,2};
        HashSet<Integer>set=new HashSet<>();
        for(int num:arr){
                if(set.contains(num)){
                    System.out.println(num);
                    break;
                }else{
                    set.add(num);
                }
        }
    }
}
