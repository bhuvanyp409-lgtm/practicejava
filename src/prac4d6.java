public class prac4d6 {
    public static void main(String[] args){
        int[] arr={2,1,5,1,3,2};
        int left=0;
        int sum=0;
        int maxlength=0;
        for(int right=0;right< arr.length;right++){
            sum+=arr[right];
            while(sum>7){
                sum-=arr[left];
                left++;
            }
            int currentLength = right - left + 1;
            if(currentLength>maxlength){
                maxlength=currentLength;
            }
        }
        System.out.println(maxlength);


    }
}
