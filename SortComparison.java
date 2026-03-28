import java.util.Random;
import java.util.Arrays;

public class SortComparison {

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000};

        for (int n : sizes) {
            System.out.println("\nNumber of elements: " + n);

            int[] original = generateArray(n);

            testSort("Selection Sort", original, SelectionSort::sort);
            testSort("Insertion Sort", original, InsertionSort::sort);
            testSort("Heap Sort", original, HeapSort::sort);
            testSort("Radix Sort", original, RadixSort::sort);
        }
    }

    static void testSort(String name, int[] original, SortAlgorithm algo) {
        int[] arr = Arrays.copyOf(original, original.length);

        long start = System.nanoTime();
        algo.sort(arr);
        long end = System.nanoTime();

        System.out.println(name + " Time: " + (end - start) / 1_000_000.0 + " ms");
    }

    interface SortAlgorithm {
        void sort(int[] arr);
    }

    // Utility method
    static int[] generateArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = rand.nextInt(10000);
        return arr;
    }
}

// Selection Sort
class SelectionSort {
    public static void sort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min = i;

            for (int j = i + 1; j < n; j++)
                if (arr[j] < arr[min])
                    min = j;

            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }
}

// Insertion Sort
class InsertionSort {
    public static void sort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}

// Heap Sort
class HeapSort {
    public static void sort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n && arr[l] > arr[largest])
            largest = l;

        if (r < n && arr[r] > arr[largest])
            largest = r;

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }
}

// Radix Sort
class RadixSort {
    public static void sort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();

        for (int exp = 1; max / exp > 0; exp *= 10)
            countingSort(arr, exp);
    }

    static void countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++)
            count[(arr[i] / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }
}
