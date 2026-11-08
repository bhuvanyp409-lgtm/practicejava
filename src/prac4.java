import java.util.HashMap;
public class prac4 {
    public static void main(String[] args){
        String word="abcdbea";
        HashMap<Character,Integer>frequency=new HashMap<>();
        for(int i=0;i<word.length();i++){
            if(frequency.containsKey(word.charAt(i))){
                    frequency.put(word.charAt(i),frequency.get(word.charAt(i))+1);
                }else {
                frequency.put(word.charAt(i),1);


            }


        }
        for(int i=0;i<word.length();i++){
            if(frequency.get(word.charAt(i))==1){
                System.out.println("first non-repeating character"+word.charAt(i));
                break;
        }

        }
    }
}
