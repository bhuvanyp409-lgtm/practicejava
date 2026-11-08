import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
public class prac3d4 {
    public static void main(String[] args){
        HashMap<Character,Integer>frequency=new HashMap<>();
        String word="programming";
            for(int i=0;i<word.length();i++) {

                if (frequency.containsKey(word.charAt(i))) {
                    frequency.put(word.charAt(i),frequency.get(word.charAt(i))+1);
                }else{
                    frequency.put(word.charAt(i),1);
                }


        }
        for(Map.Entry<Character,Integer>entry:frequency.entrySet()) {

            if (entry.getValue()>1){
                System.out.println(entry.getKey());
            }
        }
    }
}
