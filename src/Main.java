public class Main {
    public static void main(String[] args){
        String word="swiss";
        for(int i=0;i<word.length();i++){
    int count=0;
    for(int j=0;j<word.length();j++){
        if(word.charAt(i)==word.charAt(j)){
            count++;
        }
    }
            if(count==1){
                System.out.println("this is the first non-repeating character"+word.charAt(i));
                break;
            }
    }



    }
}