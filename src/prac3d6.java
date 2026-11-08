import java.util.HashMap;
public class prac3d6 {
    public static void main(String[] args){
        String s="aababcabc";
        int k=3;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<k;i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
        }
        System.out.println(map.size());
        for(int i=k;i<s.length();i++){
            map.put(s.charAt(i-k), map.get(s.charAt(i-k))-1);
            if(map.get(s.charAt(i-k))==0){
                map.remove(s.charAt(i-k));
            }
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
            System.out.println(map.size());

        }
    }
}
