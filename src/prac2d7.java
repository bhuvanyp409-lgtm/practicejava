import java.util.HashMap;
public class prac2d7 {
    public static void main(String[] args){
        int[] arr={2,1,4,2};
        int target=6;
        int currentsum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        for (int i=0;i<arr.length;i++){
            currentsum+=arr[i];
            int needed=currentsum-target;
            if(map.containsKey(needed)){
                System.out.println("found");
                break;
            }            map.put(currentsum,i);

        }
    }
}
