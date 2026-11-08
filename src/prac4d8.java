public class prac4d8 {
    public static void main(String[] args){
        int[] arr={1,3,5,7,7,7,10,12};
        int target=7;
        int left=0;
        int right= arr.length-1;
        int answer=-1;
        while(left<=right){
            int mid=left+(right-left)/2;

            if(arr[mid]==target){
                answer=mid;
                right=mid-1;
            } else if (arr[mid]<target) {
                left=mid+1;

            }else {
                right=mid-1;
            }
        }
        System.out.println(answer);
    }
}
