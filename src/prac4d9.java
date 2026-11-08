public class prac4d9 {
    static  int findmax(int[] arr,int index){
        if(index==arr.length-1){
            return arr[index];
        }
        int maxfromrest =findmax(arr,index+1);
        return Math.max(arr[index],maxfromrest);
    }
    public static void main(String[] args){
        int[] arr={6,2,9,4};
        System.out.println(findmax(arr,0));
    }
}
