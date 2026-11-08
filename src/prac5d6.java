public class prac5d6 {
    public static void main(String[] args){
        int[] arr={1,2,3,1,1,1,1};
        int left=0;
        int sum=0;
        int maxlength=0;
        for(int right=0;right< arr.length;right++){
            sum+=arr[right];

            while(sum>6){
                sum-=arr[left];
                left++;
            }
            int currentwindow=right-left+1;
            if(currentwindow>maxlength){
                maxlength=currentwindow;
            }
        }
        System.out.println(maxlength);

    }
}
