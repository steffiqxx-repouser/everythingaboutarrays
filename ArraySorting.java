import java.util.Arrays;
import java.util.Collections;

public class ArraySorting {
    public static Integer[] sortDescending(Integer[] array) {
        Integer[] sortedArray = array.clone();
        Arrays.sort(sortedArray, Collections.reverseOrder());
        return sortedArray;
    }

    public static void main(String[] args) {
        Integer[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println(Arrays.toString(sortDescending(numbers)));
    }
}
