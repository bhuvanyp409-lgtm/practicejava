import java.util.Arrays;

public class prac3d8 {
    public static void main(String[] args){
        int[] arr={6,1,9,4,2,7,3};
        int target=10;
        Arrays.sort(arr);
        int left=0;
        int right =arr.length-1;
        while (left<=right){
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
