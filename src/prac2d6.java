public class prac2d6 {
    public static void main(String[] args){
        int[] arr={4,2,7,1,8,3};
        int k=3;
        int windowsum=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];
        }
        int max=windowsum;
        for(int i=k;i<arr.length;i++){
            windowsum=windowsum-arr[i-k]+arr[i];
            if(windowsum>max){
                max=windowsum;
            }
        }
        System.out.println(max);
    }


}
