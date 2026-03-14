import java.util.*;

public class SortComparison {

    public static void main(String[] args) {

        int[] sizes = {1000, 5000, 10000};

        for (int n : sizes) {

            System.out.println("\nNumber of elements: " + n);

            int[] original = SortUtils.generateArray(n);

            testSort("Selection Sort", original, SelectionSort::sort);
            testSort("Insertion Sort", original, InsertionSort::sort);
            testSort("Heap Sort", original, HeapSort::sort);
            testSort("Radix Sort", original, RadixSort::sort);
        }
    }

    static void testSort(String name, int[] original, SortAlgorithm algo) {

        int[] arr = SortUtils.copyArray(original);

        long start = System.nanoTime();

        algo.sort(arr);

        long end = System.nanoTime();

        System.out.println(name + " Time: " + (end - start) / 1_000_000.0 + " ms");
    }

    interface SortAlgorithm {
        void sort(int[] arr);
    }
}