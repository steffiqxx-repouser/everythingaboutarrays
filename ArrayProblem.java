import java.util.Arrays;

public class ArrayProblem {
    public static int[] transform(int[] array) {
        int[] result = new int[array.length];
        for (int i = 0; i < array.length - 1; i++) {
            result[i] = array[i] + array[i + 1];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {0, 1, 1, 2, 3, 5, 8};
        System.out.println(Arrays.toString(transform(numbers)));
    }
}
