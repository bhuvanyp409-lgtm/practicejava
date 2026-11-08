public class exceptionday11 {
    public static void main(String[] args){
        int a=0;
        int b=0;
        try {
            int res=a/b;
        }catch (ArithmeticException e){
            System.out.println("error happened");
        }finally {
            System.out.println("program ened");
        }
    }
}
