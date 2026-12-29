import java.util.Arrays;

public class Helpers {
    public static void printPreview(int[] arr, int count) {
        int limit = Math.min(arr.length, count);
        for (int i = 0; i < limit; i++) {
            System.out.print(arr[i] + " ");
        }
        if (arr.length > limit) {
            System.out.print("...");
        }
        System.out.println();
    }

    public static void runSortTest(String name, int size, String condition, int[] original, boolean isSelection) {
        long totalTime = 0;
        long lastComparisons = 0;

        for (int t = 0; t < 5; t++) {
            int[] arr = Arrays.copyOf(original, original.length);
            long start = System.nanoTime();
            if (isSelection) {
                lastComparisons = SelectionSort.sort(arr);
            } else {
                lastComparisons = QuickSort.sort(arr);
            }
            long end = System.nanoTime();
            totalTime += (end - start);
        }

        long avgTime = totalTime / 5;
        System.out.printf("%-15s | %-7d | %-11s | %-15d | %-12d%n",
                name, size, condition, avgTime, lastComparisons);
    }

    public static void runSearchTest(String name, int size, String posLabel, int[] arr, int target, boolean isLinear) {
        long totalTime = 0;
        long lastComparisons = 0;

        for (int t = 0; t < 5; t++) {
            long start = System.nanoTime();
            if (isLinear) {
                lastComparisons = LinearSearch.search(arr, target).comparisons;
            } else {
                lastComparisons = FibonacciSearch.search(arr, target).comparisons;
            }
            long end = System.nanoTime();
            totalTime += (end - start);
        }

        long avgTime = totalTime / 5;
        System.out.printf("%-18s | %-7d | %-15s | %-15d | %-12d%n",
                name, size, posLabel, avgTime, lastComparisons);
    }

    public static int[] reverseArray(int[] sortedAsc) {
        int[] desc = new int[sortedAsc.length];
        for (int i = 0; i < sortedAsc.length; i++) {
            desc[i] = sortedAsc[sortedAsc.length - 1 - i];
        }
        return desc;
    }

    public static String formatSearchResult(int index, long comparisons) {
        if (index != -1) {
            return "Ditemukan di indeks " + index + " (" + comparisons + " perbandingan)";
        } else {
            return "Data tidak ditemukan (" + comparisons + " perbandingan)";
        }
    }
}
