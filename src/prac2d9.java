public class prac2d9 {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int target=20;
        int low=1;
        int high=20;
        while(low<high){
            int mid=low+(high-low)/2;
            if(mid*mid>=target){
                high=mid;
            }else {
                low=mid+1;
            }
        }System.out.println(low);

    }
}
