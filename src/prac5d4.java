import
 java.util.HashSet;
public class prac5d4 {
    public static void main(String[] args){
        String word="abcbade";
        HashSet<Character>seen=new HashSet<>();
        for(int i=0;i<word.length();i++){
            char current=word.charAt(i);
            if(seen.contains(current)){
                System.out.println(current);
                break;
            }else{
                seen.add(current);
            }
        }
    }
}
