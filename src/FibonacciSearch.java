public class FibonacciSearch {
    public static class Result {
        public int index;
        public long comparisons;

        public Result(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    public static Result search(int[] arr, int target) {
        long comparisons = 0;
        int n = arr.length;
        int fibM2 = 0;
        int fibM1 = 1;
        int fibM = fibM2 + fibM1;

        while (fibM < n) {
            fibM2 = fibM1;
            fibM1 = fibM;
            fibM = fibM2 + fibM1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibM2, n - 1);

            comparisons++;
            if (arr[i] < target) {
                fibM = fibM1;
                fibM1 = fibM2;
                fibM2 = fibM - fibM1;
                offset = i;
            } else if (arr[i] > target) {
                fibM = fibM2;
                fibM1 = fibM1 - fibM2;
                fibM2 = fibM - fibM1;
            } else {
                return new Result(i, comparisons);
            }
        }

        if (fibM1 == 1 && offset + 1 < n) {
            comparisons++;
            if (arr[offset + 1] == target) {
                return new Result(offset + 1, comparisons);
            }
        }

        return new Result(-1, comparisons);
    }
}