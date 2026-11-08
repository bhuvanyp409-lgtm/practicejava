import java.util.Arrays;

public class sortingd10 {
    public static void main(String[] args){
        int []arr={8,2,15,4,18};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int closestA=0;
        int closestB=0;
        int Mindiff=Integer.MAX_VALUE;
        for(int i=0;i<arr.length-1;i++){
           int diff=arr[i+1]-arr[i];
           if(diff<Mindiff){
               Mindiff=diff;
               closestA=arr[i];
               closestB=arr[i+1];
           }

        }System.out.println(closestA+"AND"+closestB+"is"+Mindiff);

    }
}
