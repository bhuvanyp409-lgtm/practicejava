
public class prac6d9 {

    static int countTarget(int[] arr, int index, int target) {

        // Base case: reached the end of the array
        if (index == arr.length) {
            return 0;
        }

        // Count occurrences in the remaining array
        int countFromRest = countTarget(arr, index + 1, target);

        // If the current element matches the target
        if (arr[index] == target) {
            return 1 + countFromRest;
        }

        // If it doesn't match
        return countFromRest;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 2, 7, 2};
        int target = 2;

        System.out.println(countTarget(arr, 0, target));
    }
}
