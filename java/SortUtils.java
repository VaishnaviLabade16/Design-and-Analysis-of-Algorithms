import java.util.*;

public class SortUtils {

    public static int[] generateArray(int n) {
        Random r = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = r.nextInt(100000);
        return arr;
    }

    public static int[] copyArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    public static void main(String[] args) {

        int[] arr1 = generateArray(10);
        int[] arr2 = copyArray(arr1);

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr1));

        System.out.println("Copied Array:");
        System.out.println(Arrays.toString(arr2));
    }
}