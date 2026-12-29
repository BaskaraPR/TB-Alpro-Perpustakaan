public class LinearSearch {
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
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                return new Result(i, comparisons);
            }
        }
        return new Result(-1, comparisons);
    }
}