public class prac1d7 {
    public static void
    main(String[] args){
        int[] arr={5,2,4,3,6};
        int l=1;
        int r=3;
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i< arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        int sum=prefix[r]-prefix[l-1];
        if(l==0){
            sum=prefix[r];
        }else{
            sum=prefix[r]-prefix[l-1];

        }            System.out.println(sum);


    }
}
