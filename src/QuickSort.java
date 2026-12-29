public class QuickSort {
    private static long comparisons;

    public static long sort(int[] arr) {
        comparisons = 0;
        quickSortRecursive(arr, 0, arr.length - 1);
        return comparisons;
    }

    private static void quickSortRecursive(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortRecursive(arr, low, pi - 1);
            quickSortRecursive(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        // Middle pivot prevents O(n^2) / StackOverflow on sorted arrays
        int mid = low + (high - low) / 2;
        int tempPivot = arr[mid];
        arr[mid] = arr[high];
        arr[high] = tempPivot;

        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}