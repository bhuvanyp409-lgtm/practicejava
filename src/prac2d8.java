import java.lang.reflect.Array;
import java.util.Arrays;

public class prac2d8 {
    public static void main(String[] args){
        int[] arr={10,3,7,2,8,4};
        int target=11;
        Arrays.sort(arr);
        int left=0;
        int right=arr.length-1;
        while(left<=right){
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.println(arr[left]+"+"+arr[right]+"="+target);
                break;
            } else if (sum<target) {
                left++;
            }else {
                right--;
            }

        }
    }
}
