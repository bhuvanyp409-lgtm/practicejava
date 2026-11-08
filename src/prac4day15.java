import java.util.ArrayList;
import java.util.HashMap;

public class prac4day15 {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(10);

        HashMap<Integer, Integer> frequency = new HashMap<>();

        // Iterate through numbers
        for (int num : numbers) {
            frequency.put(num, frequency.getOrDefault(num,0)+1);
            // Write your frequency-counting logic here

        }

        // Print the HashMap
        System.out.println(frequency);
    }
}