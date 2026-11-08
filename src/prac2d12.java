import java.util.HashSet;

public class prac2d12 {
    public static void main(String[] args) {

        int[] arr = {4, 2, 7, 2, 9, 4, 5};
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (!set.add(num)) {//when number is already present the set add returns falls and duplicate prints
                System.out.println("duplicates found" + num);

            }
        }
    }
}
