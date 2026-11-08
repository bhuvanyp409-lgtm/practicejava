import java.util.HashSet;
public class prac5d5 {
    public static void main(String[] args){
        int[] arr={2,7,11,25};
        HashSet<Integer>set=new HashSet<>();
        int target=9;
        for(int num:arr){
            int needed=target-num;
            if (set.contains(needed)){
                System.out.println(needed+"+"+num+"="+target);
                break;
            }
            set.add(num);
        }
        }

}
