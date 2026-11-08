public class prac5d9 {
    static int arraysum(int[] arr,int index){
        if(index==arr.length){
            return 0;
        }
        int sumformrest=arraysum(arr,index+1);
        return Math.addExact(arr[index],sumformrest);
    }
    public static void main(String[] args){
        int[] arr={2,4,6};
        System.out.println(arraysum(arr,0));
    }
}
